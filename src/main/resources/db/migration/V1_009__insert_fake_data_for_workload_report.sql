-- Insert fake data for testing workload report
-- Sử dụng 2 positions: POS_DEV và POS_BRSE

-- Insert thêm position BRSE
INSERT INTO public.positions (code, "name", created_at, updated_at)
VALUES ('POS_BRSE', 'BRSE/Project Leader', NOW(), NOW());

-- Insert more employees (Developer và BRSE)
INSERT INTO public.employees (id, full_name, position_id, created_at, updated_at)
VALUES
    (6, 'Đặng Văn Cường', (SELECT id FROM public.positions WHERE code = 'POS_DEV'), NOW(), NOW()),
    (7, 'Vũ Thị Hoa', (SELECT id FROM public.positions WHERE code = 'POS_DEV'), NOW(), NOW()),
    (8, 'Ngô Minh Đức', (SELECT id FROM public.positions WHERE code = 'POS_BRSE'), NOW(), NOW()),
    (9, 'Bùi Thu Hà', (SELECT id FROM public.positions WHERE code = 'POS_BRSE'), NOW(), NOW()),
    (10, 'Phan Văn Hùng', (SELECT id FROM public.positions WHERE code = 'POS_DEV'), NOW(), NOW());

-- Insert projects
INSERT INTO public.projects (code, "name", token, created_at, updated_at)
VALUES
    ('PRJ001', 'E-Commerce Platform', 'token_ecommerce_2024', NOW(), NOW()),
    ('PRJ002', 'Mobile Banking App', 'token_mobile_banking_2024', NOW(), NOW()),
    ('PRJ003', 'HR Management System', 'token_hrms_2024', NOW(), NOW()),
    ('PRJ004', 'CRM System', 'token_crm_2024', NOW(), NOW());

-- Insert employee-project relationships with roles and working scopes
-- BRSE thường làm Project Leader, Developer làm technical roles
INSERT INTO public.employee_projects (employee_id, project_id, project_role, working_scope, created_at, updated_at)
VALUES
    -- Project 1: E-Commerce Platform
    (1, (SELECT id FROM public.projects WHERE code = 'PRJ001'), 'Backend Developer', '100%', NOW(), NOW()),
    (2, (SELECT id FROM public.projects WHERE code = 'PRJ001'), 'Frontend Developer', '100%', NOW(), NOW()),
    (3, (SELECT id FROM public.projects WHERE code = 'PRJ001'), 'Backend Developer', '80%', NOW(), NOW()),
    (6, (SELECT id FROM public.projects WHERE code = 'PRJ001'), 'QA/Tester', '100%', NOW(), NOW()),
    (8, (SELECT id FROM public.projects WHERE code = 'PRJ001'), 'Project Leader', '50%', NOW(), NOW()),
    (9, (SELECT id FROM public.projects WHERE code = 'PRJ001'), 'Bridge SE', '60%', NOW(), NOW()),
    
    -- Project 2: Mobile Banking App
    (3, (SELECT id FROM public.projects WHERE code = 'PRJ002'), 'Tech Lead', '20%', NOW(), NOW()),
    (4, (SELECT id FROM public.projects WHERE code = 'PRJ002'), 'Mobile Developer', '100%', NOW(), NOW()),
    (5, (SELECT id FROM public.projects WHERE code = 'PRJ002'), 'Backend Developer', '100%', NOW(), NOW()),
    (7, (SELECT id FROM public.projects WHERE code = 'PRJ002'), 'QA/Tester', '100%', NOW(), NOW()),
    (8, (SELECT id FROM public.projects WHERE code = 'PRJ002'), 'Project Leader', '50%', NOW(), NOW()),
    
    -- Project 3: HR Management System
    (1, (SELECT id FROM public.projects WHERE code = 'PRJ003'), 'Backend Developer', '50%', NOW(), NOW()),
    (10, (SELECT id FROM public.projects WHERE code = 'PRJ003'), 'Full Stack Developer', '100%', NOW(), NOW()),
    (6, (SELECT id FROM public.projects WHERE code = 'PRJ003'), 'QA/Tester', '70%', NOW(), NOW()),
    (9, (SELECT id FROM public.projects WHERE code = 'PRJ003'), 'Bridge SE', '40%', NOW(), NOW()),
    
    -- Project 4: CRM System
    (2, (SELECT id FROM public.projects WHERE code = 'PRJ004'), 'Frontend Developer', '60%', NOW(), NOW()),
    (4, (SELECT id FROM public.projects WHERE code = 'PRJ004'), 'Backend Developer', '50%', NOW(), NOW()),
    (7, (SELECT id FROM public.projects WHERE code = 'PRJ004'), 'QA/Tester', '80%', NOW(), NOW());

-- Insert tasks with different points
INSERT INTO public.tasks (project_id, code, title, point, employee_id, complete_date, created_at, updated_at)
VALUES
    -- Project 1 tasks
    ((SELECT id FROM public.projects WHERE code = 'PRJ001'), 'PRJ001-T001', 'Setup project structure', 1, 1, '2024-01-15', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ001'), 'PRJ001-T002', 'Design database schema', 3, 1, '2024-01-20', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ001'), 'PRJ001-T003', 'Implement user authentication', 5, 1, '2024-02-01', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ001'), 'PRJ001-T004', 'Create product listing page', 2, 2, '2024-01-25', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ001'), 'PRJ001-T005', 'Implement shopping cart', 4, 2, '2024-02-05', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ001'), 'PRJ001-T006', 'Payment gateway integration', 5, 3, '2024-02-10', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ001'), 'PRJ001-T007', 'API development', 3, 3, '2024-01-30', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ001'), 'PRJ001-T008', 'Write test cases', 2, 6, '2024-02-08', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ001'), 'PRJ001-T009', 'Execute test scenarios', 1, 6, '2024-02-12', NOW(), NOW()),
    
    -- Project 2 tasks
    ((SELECT id FROM public.projects WHERE code = 'PRJ002'), 'PRJ002-T001', 'Mobile app architecture', 4, 3, '2024-01-18', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ002'), 'PRJ002-T002', 'Login screen UI', 2, 4, '2024-01-22', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ002'), 'PRJ002-T003', 'Account balance feature', 3, 4, '2024-02-03', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ002'), 'PRJ002-T004', 'Transaction history', 3, 4, '2024-02-07', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ002'), 'PRJ002-T005', 'Backend API for transactions', 4, 5, '2024-02-02', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ002'), 'PRJ002-T006', 'Security implementation', 5, 5, '2024-02-15', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ002'), 'PRJ002-T007', 'Regression testing', 2, 7, '2024-02-14', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ002'), 'PRJ002-T008', 'Performance testing', 3, 7, '2024-02-18', NOW(), NOW()),
    
    -- Project 3 tasks
    ((SELECT id FROM public.projects WHERE code = 'PRJ003'), 'PRJ003-T001', 'Employee management module', 3, 1, '2024-01-28', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ003'), 'PRJ003-T002', 'Leave management system', 4, 1, '2024-02-06', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ003'), 'PRJ003-T003', 'Payroll calculation', 5, 10, '2024-02-11', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ003'), 'PRJ003-T004', 'Report generation', 2, 10, '2024-02-16', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ003'), 'PRJ003-T005', 'Unit testing', 1, 6, '2024-02-13', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ003'), 'PRJ003-T006', 'Integration testing', 2, 6, '2024-02-17', NOW(), NOW()),
    
    -- Project 4 tasks
    ((SELECT id FROM public.projects WHERE code = 'PRJ004'), 'PRJ004-T001', 'Customer dashboard design', 2, 2, '2024-01-26', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ004'), 'PRJ004-T002', 'Contact management', 3, 2, '2024-02-04', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ004'), 'PRJ004-T003', 'Sales pipeline feature', 4, 4, '2024-02-09', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ004'), 'PRJ004-T004', 'Email integration', 3, 4, '2024-02-19', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ004'), 'PRJ004-T005', 'UI testing', 1, 7, '2024-02-20', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ004'), 'PRJ004-T006', 'Functional testing', 2, 7, '2024-02-21', NOW(), NOW());

-- Add some more tasks with recent dates for current month testing
INSERT INTO public.tasks (project_id, code, title, point, employee_id, complete_date, created_at, updated_at)
VALUES
    ((SELECT id FROM public.projects WHERE code = 'PRJ001'), 'PRJ001-T010', 'Fix bug in checkout', 1, 1, '2024-02-25', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ001'), 'PRJ001-T011', 'Optimize database queries', 3, 3, '2024-02-26', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ002'), 'PRJ002-T009', 'Update UI design', 2, 4, '2024-02-24', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ003'), 'PRJ003-T007', 'Add new reports', 2, 10, '2024-02-23', NOW(), NOW()),
    ((SELECT id FROM public.projects WHERE code = 'PRJ004'), 'PRJ004-T007', 'Refactor code', 1, 2, '2024-02-22', NOW(), NOW());
