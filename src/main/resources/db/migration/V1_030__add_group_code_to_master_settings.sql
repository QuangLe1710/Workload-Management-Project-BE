-- Add group_code column to master_settings table
ALTER TABLE master_settings ADD COLUMN group_code VARCHAR(100);

-- Assign group_code to existing data
UPDATE master_settings SET group_code = 'JIRA_CONFIG'
WHERE code IN ('DEFAULT_JIRA_TOKEN', 'DEFAULT_CRAWL_JIRA_TIME');

UPDATE master_settings SET group_code = 'AUTH_CONFIG'
WHERE code IN ('ACCESS_TOKEN_SECRET', 'ACCESS_TOKEN_EXPIRATION', 'REFRESH_TOKEN_EXPIRATION');

UPDATE master_settings SET group_code = 'UI_COLOR_CONFIG'
WHERE code IN ('PRIMARY_COLOR', 'SECONDARY_COLOR', 'SUCCESS_COLOR', 'WARNING_COLOR', 'ERROR_COLOR', 'INFO_COLOR');

UPDATE master_settings SET group_code = 'REPORT_CONFIG'
WHERE code IN ('REPORT_FILE_NAME_FORMAT', 'REPORT_DATE_FORMAT', 'REPORT_TIME_FORMAT', 'REPORT_DEFAULT_FORMAT');

UPDATE master_settings SET group_code = 'WORKLOAD_CONFIG'
WHERE code IN ('WORKLOAD_MONTH_START_DAY', 'WORKLOAD_MONTH_END_DAY', 'WORKLOAD_WEEK_START_DAY', 'WORKLOAD_CALCULATION_TIMEZONE');

UPDATE master_settings SET group_code = 'SYSTEM_CONFIG'
WHERE group_code IS NULL AND code IN ('SYSTEM_LOCALE', 'MAX_FILE_UPLOAD_SIZE', 'PAGINATION_DEFAULT_SIZE', 'CUTOFF_DAY');

-- Any remaining records without group_code get SYSTEM_CONFIG
UPDATE master_settings SET group_code = 'SYSTEM_CONFIG'
WHERE group_code IS NULL;

-- Now make group_code NOT NULL
ALTER TABLE master_settings ALTER COLUMN group_code SET NOT NULL;

-- Drop old unique constraint on code (from init schema)
ALTER TABLE master_settings DROP CONSTRAINT IF EXISTS master_settings_code_key;

-- Add unique constraint on (code, group_code) pair
ALTER TABLE master_settings ADD CONSTRAINT uq_master_settings_code_group_code UNIQUE (code, group_code);
