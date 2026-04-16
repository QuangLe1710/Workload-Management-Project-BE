-- Insert tasks for WORKLOAD project
-- Employee IDs: 63200916 (NGO XUAN BACH), 63200718 (PHAN THANH DAT), 63200926 (LE MINH QUANG),
--               63200708 (NGUYEN VAN QUY), 63200712 (DUONG VAN TAI)
-- Project code: DC-LOCAL-WORKLOAD

INSERT INTO tasks
    (project_id, code, title, short_description, point, employee_id, start_date, due_date, complete_date,
     is_error, request_type, deleted_at, created_at, updated_at)
SELECT
    p.id,
    t.code,
    t.title,
    t.short_description,
    t.point,
    t.employee_id,
    t.start_date,
    t.due_date,
    t.complete_date,
    false,
    NULL,
    NULL,
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
FROM (
    VALUES
    -- code, title, short_description, point, employee_id, start_date, due_date, complete_date
    ('WORKLOAD_BE_001',  NULL, 'Tạo api đăng nhập, authentication, seeder khởi chạy project tạo tài khoản mặc định', 2, 63200916, '2026-02-24 00:00:00'::timestamp, NULL::timestamp,                   '2026-02-25 00:00:00'::timestamp),
    ('WORKLOAD_BE_003',  NULL, 'api tính năng đổi mật khẩu user đang đăng nhập',                                     1, 63200718, '2026-03-04 00:00:00'::timestamp, NULL::timestamp,                   '2026-03-04 00:00:00'::timestamp),
    ('WORKLOAD_BE_004',  NULL, 'Api đọc file excel workload lấy dữ liệu và insert to database',                       3, 63200926, '2026-02-26 00:00:00'::timestamp, NULL::timestamp,                   '2026-02-27 00:00:00'::timestamp),
    ('WORKLOAD_BE_005',  NULL, 'api lưu phần cấu hình access token, api lưu cấu hình color value',                   1, 63200916, '2026-02-25 00:00:00'::timestamp, NULL::timestamp,                   '2026-02-26 00:00:00'::timestamp),
    ('WORKLOAD_BE_006',  NULL, 'Crawl data trong wire work job schedue/manual',                                       4, 63200718, '2026-02-25 00:00:00'::timestamp, NULL::timestamp,                   '2026-02-27 00:00:00'::timestamp),
    ('WORKLOAD_BE_008',  NULL, 'Tính năng xuất báo cáo theo file mẫu (theo dữ liệu filter)',                          4, 63200916, '2026-02-26 00:00:00'::timestamp, NULL::timestamp,                   '2026-02-27 00:00:00'::timestamp),
    ('WORKLOAD_BE_010',  NULL, 'API cho các chart và thống kê tương ứng',                                             3, 63200718, '2026-02-24 00:00:00'::timestamp, NULL::timestamp,                   '2026-02-24 00:00:00'::timestamp),
    ('WORKLOAD_BE_012',  NULL, 'api CRUD employee',                                                                   2, 63200926, '2026-02-24 00:00:00'::timestamp, NULL::timestamp,                   '2026-02-26 00:00:00'::timestamp),
    ('WORKLOAD_BE_017',  NULL, 'API cho quản lý project',                                                             2, 63200718, '2026-02-24 00:00:00'::timestamp, NULL::timestamp,                   '2026-02-25 00:00:00'::timestamp),
    ('WORKLOAD_BE_018',  NULL, 'BE cho hiển thị thông tin các task import và crawl về hệ thống',                      1, 63200718, '2026-03-03 00:00:00'::timestamp, NULL::timestamp,                   '2026-03-03 00:00:00'::timestamp),
    ('WORKLOAD_BE_BASE_001', NULL, 'Code Base BE migration, seed init database',                                      2, 63200916, NULL::timestamp,                  NULL::timestamp,                   '2026-02-12 00:00:00'::timestamp),
    ('WORKLOAD_BE_SYS_008', NULL, 'Phân tích yêu cầu tính năng import crawl data và report, thiết kế giao diện',     2, 63200718, NULL::timestamp,                  NULL::timestamp,                   '2026-02-04 00:00:00'::timestamp),
    ('WORKLOAD_DB_001',  NULL, 'update database 23_02_2026',                                                          1, 63200916, '2026-02-23 00:00:00'::timestamp, NULL::timestamp,                   '2026-02-23 00:00:00'::timestamp),
    ('WORKLOAD_FE_001',  NULL, 'Thiết kế/ triển khai giao diện login hệ thống',                                       1, 63200708, NULL::timestamp,                  NULL::timestamp,                   '2026-02-25 00:00:00'::timestamp),
    ('WORKLOAD_FE_004',  NULL, 'Giao diện button cho phép upload các file workload',                                  2, 63200712, '2026-02-23 00:00:00'::timestamp, NULL::timestamp,                   '2026-02-26 00:00:00'::timestamp),
    ('WORKLOAD_FE_006',  NULL, 'Thêm button crawl data trong wire thủ công',                                          1, 63200712, '2026-03-03 00:00:00'::timestamp, NULL::timestamp,                   '2026-03-03 00:00:00'::timestamp),
    ('WORKLOAD_FE_007',  NULL, 'FE hiển thị list, filter thông tin workload theo khoảng thời gian',                   3, 63200712, '2026-03-03 00:00:00'::timestamp, NULL::timestamp,                   '2026-03-03 00:00:00'::timestamp),
    ('WORKLOAD_FE_008',  NULL, 'Button xuất báo cáo workload theo mẫu output',                                        4, 63200712, '2026-02-26 00:00:00'::timestamp, NULL::timestamp,                   '2026-03-03 00:00:00'::timestamp),
    ('WORKLOAD_FE_012',  NULL, 'giao diện CRUD thông tin employee',                                                   1, 63200708, '2026-02-26 00:00:00'::timestamp, NULL::timestamp,                   '2026-03-02 00:00:00'::timestamp),
    ('WORKLOAD_FE_015',  NULL, 'Xuất báo cáo theo format file name config và báo cáo theo mốc thời gian',             4, 63200712, '2026-03-02 00:00:00'::timestamp, NULL::timestamp,                   '2026-03-03 00:00:00'::timestamp),
    ('WORKLOAD_FE_SYS_008', NULL, 'Phân tích yêu cầu tính năng import crawl data và report, thiết kế giao diện',     2, 63200708, NULL::timestamp,                  NULL::timestamp,                   '2026-02-04 00:00:00'::timestamp),
    ('WORKLOAD_SYS_001', NULL, 'Thiết kế giao diện hệ thống',                                                         2, 63200708, NULL::timestamp,                  NULL::timestamp,                   '2026-02-04 00:00:00'::timestamp),
    ('WORKLOAD_SYS_002', NULL, 'Dựng Base FE nextjs, tailwinds, các component chung design ui',                       2, 63200708, NULL::timestamp,                  NULL::timestamp,                   '2026-02-04 00:00:00'::timestamp),
    ('WORKLOAD_SYS_003', NULL, 'Phân tích yêu cầu thiết kế DB (scheme), kiến trúc dự án BE java',                    1, 63200916, NULL::timestamp,                  NULL::timestamp,                   '2026-02-04 00:00:00'::timestamp),
    ('WORKLOAD_SYS_006', NULL, 'Phân tích tính năng crawl data, dữ liệu trong jira',                                  1, 63200718, '2026-02-25 00:00:00'::timestamp, NULL::timestamp,                   '2026-02-25 00:00:00'::timestamp),
    ('WORKLOAD_SYS_007', NULL, 'Thiết kế giao diện màn hình login',                                                   1, 63200708, NULL::timestamp,                  NULL::timestamp,                   '2026-02-04 00:00:00'::timestamp)
) AS t(code, title, short_description, point, employee_id, start_date, due_date, complete_date)
JOIN projects p ON p.code = 'DC-LOCAL-WORKLOAD'
ON CONFLICT (code, project_id) DO NOTHING;
