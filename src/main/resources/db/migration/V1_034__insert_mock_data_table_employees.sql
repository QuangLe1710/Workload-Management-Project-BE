INSERT INTO employees
(id, full_name, position_id, deleted_at, created_at, updated_at, employee_id, team_id)
VALUES
(nextval('employees_id_seq'::regclass), 'VU VAN THANH', 1, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, '63200333', 1),
(nextval('employees_id_seq'::regclass), 'PHUNG THANH DO', 2, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, '63200334', 2),
(nextval('employees_id_seq'::regclass), 'NANA NANA ANHDOMIXI', 5, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, '63200335', 3);