-- V1_026__add_employee_id_column.sql

-- Thêm cột employee_id vào bảng employees
ALTER TABLE public.employees
    ADD COLUMN employee_id VARCHAR(8);

-- Tạo sequence và gán auto increment cho cột id
CREATE SEQUENCE IF NOT EXISTS employees_id_seq;

ALTER TABLE public.employees
    ALTER COLUMN id SET DEFAULT nextval('employees_id_seq');

-- Đồng bộ sequence với id lớn nhất hiện tại tránh bị trùng
SELECT setval('employees_id_seq', COALESCE((SELECT MAX(id) FROM public.employees), 0) + 1, false);

-- Nếu cần unique constraint cho employee_id
-- ALTER TABLE public.employees ADD CONSTRAINT uq_employee_id UNIQUE (employee_id);