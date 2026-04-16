ALTER TABLE employee_projects
ADD CONSTRAINT uk_employee_project_unique UNIQUE (employee_id, project_id);