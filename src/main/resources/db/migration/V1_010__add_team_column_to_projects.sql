-- Add team column to projects table
ALTER TABLE "projects" ADD COLUMN "team" varchar;

COMMENT ON COLUMN "projects"."team" IS 'Team name that the project belongs to';
