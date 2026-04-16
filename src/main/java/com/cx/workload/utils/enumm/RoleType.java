package com.cx.workload.utils.enumm;

public enum RoleType {

    ADMIN("ADMIN"),
    TEAM_LEADER("TEAM_LEADER"),
    REPORTER("REPORTER"),
    USER("USER");

    private final String code;

    RoleType(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    /**
     * Trả về array tất cả role codes — dùng cho hasAnyRole()
     */
    public static String[] allCodes() {
        return java.util.Arrays.stream(values())
                .map(RoleType::getCode)
                .toArray(String[]::new);
    }

}