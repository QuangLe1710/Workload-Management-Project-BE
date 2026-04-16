package com.cx.workload.utils;

import com.cx.workload.mapper.RefreshTokenMapper;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import com.cx.workload.config.security.service.UserDetailsImpl;
import com.cx.workload.entity.RefreshToken;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.*;

@Component
@RequiredArgsConstructor
@Getter
@Setter
public class JwtUtils {

    private static final Logger logger = LoggerFactory.getLogger(JwtUtils.class);
    private static final JWSAlgorithm HMAC_SHA256_ALGORITHM = JWSAlgorithm.HS256;

    private static final String CLAIM_USER_ID = "userId";
    private static final String CLAIM_USERNAME = "username";
    private static final String CLAIM_ROLE_ID = "roleId";
    private static final String CLAIM_ROLE_CODE = "roleCode";
    private static final String CLAIM_ROLE_NAME = "roleName";
    private static final String CLAIM_TEAM_ID = "teamId";
    private static final String CLAIM_TEAM_CODE = "teamCode";
    private static final String CLAIM_TEAM_NAME = "teamName";

    private SecretKey SECRET_KEY;
    private SecretKey SECRET_REFRESH_KEY;

    @Value("${workload.jwt.secret}")
    private String secret;

    @Value("${workload.jwt.refreshSecret}")
    private String refreshSecret;

    @Value("${workload.jwt.expiration}")
    private int expiration;

    @Value("${workload.jwt.refreshExpiration}")
    private long refreshExpiration;

    private final RefreshTokenMapper refreshTokenMapper;

    /**
     * Generate SecretKeys after properties are set
     */
    @PostConstruct
    public void generate() {
        SECRET_KEY = createSecretKey(secret);
        SECRET_REFRESH_KEY = createSecretKey(refreshSecret);
    }

    /**
     * Create SecretKey from base64 encoded string
     *
     * @param key base64 encoded key string
     * @return SecretKey
     */
    private SecretKey createSecretKey(String key) {
        return new SecretKeySpec(Base64.getDecoder().decode(key), "HmacSHA256");
    }

    /**
     * Extract token from Authorization header
     *
     * @param request HTTP request
     * @return JWT token string or null if not present
     */
    public String extractTokenFromRequest(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        return (header != null && header.startsWith("Bearer ")) ? header.substring(7) : null;
    }

    /**
     * Generate Access Token
     *
     * @param userDetails UserDetailsImpl
     * @return JWT access token string
     */
    public String generateAccessToken(UserDetailsImpl userDetails) {
        Map<String, Object> claims = createClaims(userDetails);
        return buildToken(claims, userDetails.getUsername(), expiration, SECRET_KEY);
    }

    /**
     * Generate Refresh Token and save to database
     *
     * @param userDetails UserDetailsImpl
     * @return JWT refresh token string
     */
    public String generateRefreshToken(UserDetailsImpl userDetails) {
        Map<String, Object> claims = createClaims(userDetails);
        String token = buildToken(claims, userDetails.getUsername(), refreshExpiration, SECRET_REFRESH_KEY);
        saveRefreshToken(token, userDetails.getUserId());
        return token;
    }

    /**
     * Create claims map from UserDetailsImpl
     *
     * @param user UserDetailsImpl
     * @return Map of claims
     */
    private Map<String, Object> createClaims(UserDetailsImpl user) {
        Map<String, Object> claims = new HashMap<>();
        claims.put(CLAIM_USER_ID, user.getUserId());
        claims.put(CLAIM_USERNAME, user.getUsername());

        if (user.getRoleCode() != null) {
            claims.put(CLAIM_ROLE_ID, user.getRoleId());
            claims.put(CLAIM_ROLE_CODE, user.getRoleCode());
            claims.put(CLAIM_ROLE_NAME, user.getRoleName());
        }
        if (user.getTeamId() != null) {
            claims.put(CLAIM_TEAM_ID, user.getTeamId());
            claims.put(CLAIM_TEAM_CODE, user.getTeamCode());
            claims.put(CLAIM_TEAM_NAME, user.getTeamName());
        }

        return claims;
    }

    /**
     * Build JWT token
     *
     * @param claims   Map<String, Object>
     * @param subject  String
     * @param duration long
     * @param key      SecretKey
     * @return String JWT token
     */
    private String buildToken(Map<String, Object> claims,
                              String subject,
                              long duration,
                              SecretKey key) {
        try {
            Date now = new Date();
            Date exp = new Date(System.currentTimeMillis() + duration);

            JWTClaimsSet.Builder builder = new JWTClaimsSet.Builder()
                    .subject(subject)
                    .issueTime(now)
                    .expirationTime(exp);

            claims.forEach(builder::claim);
            JWTClaimsSet claimsSet = builder.build();

            JWSHeader header = new JWSHeader(HMAC_SHA256_ALGORITHM);
            SignedJWT signedJWT = new SignedJWT(header, claimsSet);

            JWSSigner signer = new MACSigner(key.getEncoded());
            signedJWT.sign(signer);

            return signedJWT.serialize();
        } catch (Exception e) {
            logger.error("Error building JWT: {}", e.getMessage());
            throw new RuntimeException("Cannot build JWT token", e);
        }
    }

    /**
     * Save refresh token to database
     *
     * @param token  String
     * @param userId Long
     */
    private void saveRefreshToken(String token, Long userId) {
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUserId(userId);
        refreshToken.setToken(token);
        refreshToken.setRevoked(false);
        refreshToken.setExpiryDate(LocalDateTime.now().plusSeconds(refreshExpiration / 1000));
        refreshTokenMapper.insert(refreshToken);
    }

    /**
     * Get claims from token
     *
     * @param token    String
     * @param isAccess boolean
     * @return JWTClaimsSet
     */
    public JWTClaimsSet getClaimsFromToken(String token, boolean isAccess) {
        try {
            SecretKey key = isAccess ? SECRET_KEY : SECRET_REFRESH_KEY;
            SignedJWT signedJWT = SignedJWT.parse(token);
            JWSVerifier verifier = new MACVerifier(key.getEncoded());

            if (!signedJWT.verify(verifier)) {
                throw new RuntimeException("Invalid JWT signature");
            }
            return signedJWT.getJWTClaimsSet();
        } catch (ParseException | JOSEException e) {
            logger.error("Failed to parse JWT: {}", e.getMessage());
            throw new RuntimeException("Invalid JWT token", e);
        }
    }

    /**
     * Get username from token
     *
     * @param token    String
     * @param isAccess boolean
     * @return String username
     */
    public String getUsernameFromToken(String token, boolean isAccess) {
        return getClaimsFromToken(token, isAccess).getSubject();
    }

    /**
     * Validate token
     *
     * @param token    String
     * @param isAccess boolean
     * @return boolean valid or not
     */
    public boolean validateToken(String token, boolean isAccess) {
        try {
            JWTClaimsSet claims = getClaimsFromToken(token, isAccess);
            Date exp = claims.getExpirationTime();

            return claims.getSubject() != null && exp != null && exp.after(new Date());
        } catch (Exception e) {
            logger.error("JWT validation error: {}", e.getMessage());
            return false;
        }
    }

    /**
     * Create UserDetailsImpl from claims
     *
     * @param claims JWTClaimsSet
     * @return UserDetailsImpl
     */
    public UserDetailsImpl createUserDetails(JWTClaimsSet claims) {
        try {
            Long userId = claims.getLongClaim(CLAIM_USER_ID);
            String username = claims.getStringClaim(CLAIM_USERNAME);
            Long roleId = claims.getLongClaim(CLAIM_ROLE_ID);
            String roleCode = claims.getStringClaim(CLAIM_ROLE_CODE);
            String roleName = claims.getStringClaim(CLAIM_ROLE_NAME);
            Long teamId = claims.getLongClaim(CLAIM_TEAM_ID);
            String teamCode = claims.getStringClaim(CLAIM_TEAM_CODE);
            String teamName = claims.getStringClaim(CLAIM_TEAM_NAME);

            List<SimpleGrantedAuthority> authorities = (roleCode != null && !roleCode.isEmpty())
                    ? Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + roleCode))
                    : Collections.emptyList();

            UserDetailsImpl userDetails = new UserDetailsImpl(username, authorities);
            userDetails.setUserId(userId);
            userDetails.setRoleId(roleId);
            userDetails.setRoleCode(roleCode);
            userDetails.setRoleName(roleName);
            userDetails.setTeamId(teamId);
            userDetails.setTeamCode(teamCode);
            userDetails.setTeamName(teamName);
            userDetails.setAuthorities(authorities);

            return userDetails;
        } catch (Exception e) {
            logger.error("Error parsing claims into UserDetailsImpl: {}", e.getMessage());
            throw new RuntimeException("Error parsing claims into UserDetailsImpl", e);
        }
    }
}