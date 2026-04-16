-- ── Truncate ───────────────────────────────────────────────────────────────
TRUNCATE TABLE users   RESTART IDENTITY CASCADE;
TRUNCATE TABLE roles   RESTART IDENTITY CASCADE;

-- ── Roles ─────────────────────────────────────────────────────────────────
INSERT INTO roles (code, name, created_at, updated_at)
VALUES
    ('ADMIN',       'Administrator', NOW(), NOW()),
    ('TEAM_LEADER', 'Team Leader',   NOW(), NOW()),
    ('REPORTER',    'Reporter',      NOW(), NOW()),
    ('USER',        'User',          NOW(), NOW())
    ON CONFLICT (code) DO NOTHING;


-- ── Default accounts ──────────────────────────────────────────────────────
INSERT INTO users (username, password, is_active, role_id, created_at, updated_at)
VALUES (
           'admin',
           '$2a$10$N5IcXnwiLy/Ljyq1QMU.A.RCA6YLsnxQCIAQy4EhtpYga8ehGTD7a',
           true,
           (SELECT id FROM roles WHERE code = 'ADMIN'),
           NOW(),
           NOW()
       )
    ON CONFLICT (username) DO NOTHING;

INSERT INTO users (username, password, is_active, role_id, created_at, updated_at)
VALUES (
           'team_leader',
           '$2a$10$xUnGCqlnIltSs3WbG9DDE.X8D7wQ5pRK8ZeG2P3KfW47jQpPd5mGm',
           true,
           (SELECT id FROM roles WHERE code = 'TEAM_LEADER'),
           NOW(),
           NOW()
       )
    ON CONFLICT (username) DO NOTHING;

INSERT INTO users (username, password, is_active, role_id, created_at, updated_at)
VALUES (
           'reporter',
           '$2a$10$Kbnwa/Z/LU56P5Ud1NANkuPR6oTaoVrnZ0e57XsGHE/tWmq74FTwy',
           true,
           (SELECT id FROM roles WHERE code = 'REPORTER'),
           NOW(),
           NOW()
       )
    ON CONFLICT (username) DO NOTHING;

INSERT INTO users (username, password, is_active, role_id, created_at, updated_at)
VALUES (
           'user',
           '$2a$10$DWsvivlwTlUU/uVaSNNAju98vQh2e/nHWYuBYZ6F9OqHlXaI/t90y',
           true,
           (SELECT id FROM roles WHERE code = 'USER'),
           NOW(),
           NOW()
       )
    ON CONFLICT (username) DO NOTHING;