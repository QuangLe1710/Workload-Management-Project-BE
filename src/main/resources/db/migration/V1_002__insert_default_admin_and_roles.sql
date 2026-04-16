-- Insert default admin and roles

INSERT INTO roles (code, name)
SELECT 'ROLE_ADMIN', 'Team Lead / Admin'
WHERE NOT EXISTS (
    SELECT 1 FROM roles WHERE code = 'ROLE_ADMIN'
);

INSERT INTO roles (code, name)
SELECT 'ROLE_BRSE_PL', 'BRSE / Project Leader'
WHERE NOT EXISTS (
    SELECT 1 FROM roles WHERE code = 'ROLE_BRSE_PL'
);

INSERT INTO users (username, password, is_active, role_id, created_at)
SELECT
    'administrator',
    '$2b$10$/fmoCDByJVB0vjllBZREXOIjrZYgN8NgmbS9YsM5RfuMVKOCat0Um',
    true,
    r.id,
    now()
FROM roles r
WHERE r.code = 'ROLE_ADMIN'
  AND NOT EXISTS (
    SELECT 1 FROM users WHERE username = 'administrator'
);
