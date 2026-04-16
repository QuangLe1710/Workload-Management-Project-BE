ALTER TABLE tasks
ADD COLUMN url VARCHAR(500),
ADD COLUMN is_error BOOLEAN DEFAULT FALSE;

INSERT INTO employees (
    id,
    full_name,
    position_id,
    deleted_at,
    created_at,
    updated_at
)
VALUES(
    63200718,
    'Phan Thành Đạt',
    1,
    NULL,
    NOW(),
    NOW()
),
(
    63200464,
    'Ngô Thị Vân Anh',
    1,
    NULL,
    NOW(),
    NOW()
    );

INSERT INTO projects (
    id,
    code,
    name,
    token,
    deleted_at,
    created_at,
    updated_at
)
VALUES (
    50,
    'SVBPP082',
    'CX team management',
    'tokenProjectCode',
    NULL,
    NOW(),
    NOW()
);


INSERT INTO employee_projects (
    employee_id,
    project_id,
    project_role,
    working_scope,
    status,
    deleted_at,
    created_at,
    updated_at
)
VALUES
(
    63200718,
    50,
    'Backend Developer',
    '100%',
    NULL,
    NULL,
    NOW(),
    NOW()
),
(
    63200464,
    50,
    'QA/Tester',
    '100%',
    NULL,
    NULL,
    NOW(),
    NOW()
);