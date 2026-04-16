INSERT INTO tasks
(project_id, code, title, point, employee_id, complete_date, deleted_at, created_at, updated_at, url, is_error, due_date, start_date, request_type, short_description)
VALUES
-- Task 1: Point 3, hoàn thành cuối tháng 3 (Test c3)
(1, 'WORKLOAD-001', 'Dashboard interface design', 3, 63200926, '2026-03-26 10:30:00', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'https://jira.com/WORKLOAD-001', false, '2026-03-26 17:00:00', '2026-03-25 08:00:00', 'New Feature', 'Vẽ UI/UX cho màn hình Dashboard'),

-- Task 2: Point 2, hoàn thành cuối tháng 3 (Test c2)
(1, 'WORKLOAD-002', 'Write an API to get employee details.', 2, 63200926, '2026-03-28 16:00:00', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'https://jira.com/WORKLOAD-002', false, '2026-03-28 17:00:00', '2026-03-27 08:00:00', 'Task', 'API get chi tiết nhân viên kèm point'),

-- Task 3: Point 1, hoàn thành đầu tháng 4 (Test c1)
(1, 'WORKLOAD-003', 'Fix the bug that displays the chart incorrectly.', 1, 63200926, '2026-04-05 14:15:00', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'https://jira.com/WORKLOAD-003', false, '2026-04-05 17:00:00', '2026-04-04 08:00:00', 'Bug', 'Sửa lỗi chart không nhận data c1 đến c5'),

-- Task 4: Point 4, hoàn thành giữa tháng 4 (Test c4)
(1, 'WORKLOAD-004', 'Optimizing SQL queries', 4, 63200926, '2026-04-12 11:45:00', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'https://jira.com/WORKLOAD-004', false, '2026-04-15 17:00:00', '2026-04-10 08:00:00', 'Improvement', 'Dùng Window function và CASE WHEN để tối ưu'),

-- Task 5: Point 5, hoàn thành sát ngày chốt 25/04 (Test c5)
(1, 'WORKLOAD-005', 'Deploy the system to the Dev environment.', 5, 63200926, '2026-04-20 09:30:00', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'https://jira.com/WORKLOAD-005', false, '2026-04-20 17:00:00', '2026-04-18 08:00:00', 'Task', 'Setup CI/CD và deploy test');