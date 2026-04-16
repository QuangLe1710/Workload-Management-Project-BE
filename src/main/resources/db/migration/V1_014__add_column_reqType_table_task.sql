--add column request_type to table tasks
ALTER TABLE tasks
ADD COLUMN request_type VARCHAR(255);
