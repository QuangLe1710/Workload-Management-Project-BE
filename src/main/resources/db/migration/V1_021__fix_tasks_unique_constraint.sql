ALTER TABLE tasks DROP CONSTRAINT IF EXISTS tasks_project_id_key;

ALTER TABLE tasks DROP CONSTRAINT IF EXISTS tasks_code_key;

ALTER TABLE tasks ADD CONSTRAINT uk_tasks_code_project_id UNIQUE (code, project_id);