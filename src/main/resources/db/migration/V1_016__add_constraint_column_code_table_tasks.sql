-- Add constraint: Column 'code' cannot be duplicated
ALTER TABLE tasks ADD CONSTRAINT uq_task_code UNIQUE (code);