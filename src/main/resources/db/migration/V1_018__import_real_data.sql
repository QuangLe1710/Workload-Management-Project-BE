TRUNCATE TABLE
    public.employee_projects,
    public.tasks,
    public.employees,
    public.projects
RESTART IDENTITY CASCADE;

INSERT INTO public.employees (id, full_name, position_id, created_at, updated_at)
VALUES
    (63200916, 'NGO XUAN BACH', (SELECT id FROM public.positions WHERE code = 'POS_DEV'), NOW(), NOW()),
    (63200424, 'NGUYEN VAN HOANG', (SELECT id FROM public.positions WHERE code = 'POS_DEV'), NOW(), NOW()),
    (63200712, 'DUONG VAN TAI', (SELECT id FROM public.positions WHERE code = 'POS_DEV'), NOW(), NOW()),
    (63200926, 'LE MINH QUANG', (SELECT id FROM public.positions WHERE code = 'POS_DEV'), NOW(), NOW()),
    (63200708, 'NGUYEN VAN QUY', (SELECT id FROM public.positions WHERE code = 'POS_DEV'), NOW(), NOW()),
    (63200718, 'PHAN THANH DAT', (SELECT id FROM public.positions WHERE code = 'POS_DEV'), NOW(), NOW())
    ON CONFLICT (id) DO NOTHING;

INSERT INTO public.employees (id, full_name, position_id, created_at, updated_at)
VALUES
    (63200464, 'NGO THI VAN ANH', (SELECT id FROM public.positions WHERE code = 'POS_BRSE'), NOW(), NOW())
    ON CONFLICT (id) DO NOTHING;

INSERT INTO public.projects (code, "name", team, "token", created_at, updated_at)
VALUES (
           'DC-LOCAL-WORKLOAD',
           'WORKLOAD',
           'Digital Commerce Team',
           NULL,
           NOW(),
           NOW()
       )
    ON CONFLICT DO NOTHING;

INSERT INTO public.employee_projects (employee_id, project_id, project_role, working_scope, status, created_at, updated_at)
SELECT
    e.id,
    (SELECT id FROM public.projects WHERE code = 'DC-LOCAL-WORKLOAD' LIMIT 1),
    CASE
        WHEN p.code = 'POS_DEV' THEN 'Developer'
        WHEN p.code = 'POS_BRSE' THEN 'BRSE/Project Leader'
        ELSE 'Member'
END,
    null,
    'ACTIVE',
    NOW(),
    NOW()
FROM public.employees e
JOIN public.positions p ON e.position_id = p.id
WHERE e.id IN (
    63200916,
    63200424,
    63200712,
    63200926,
    63200708,
    63200718,
    63200464
)
ON CONFLICT (employee_id, project_id) DO NOTHING;