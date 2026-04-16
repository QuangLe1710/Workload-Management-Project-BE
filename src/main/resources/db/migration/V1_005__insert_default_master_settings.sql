-- Insert default master settings data

-- Access Token Configuration
INSERT INTO "master_settings" ("code", "value", "description", "created_at", "updated_at")
VALUES ('ACCESS_TOKEN_SECRET', 'your-secret-key-here-change-in-production', 
        'Secret key for JWT access token generation', NOW(), NOW());

INSERT INTO "master_settings" ("code", "value", "description", "created_at", "updated_at")
VALUES ('ACCESS_TOKEN_EXPIRATION', '3600', 
        'Access token expiration time in seconds (default: 1 hour)', NOW(), NOW());

INSERT INTO "master_settings" ("code", "value", "description", "created_at", "updated_at")
VALUES ('REFRESH_TOKEN_EXPIRATION', '2592000', 
        'Refresh token expiration time in seconds (default: 30 days)', NOW(), NOW());

-- Color Configuration
INSERT INTO "master_settings" ("code", "value", "description", "created_at", "updated_at")
VALUES ('PRIMARY_COLOR', '#1976D2', 
        'Primary color for UI theme', NOW(), NOW());

INSERT INTO "master_settings" ("code", "value", "description", "created_at", "updated_at")
VALUES ('SECONDARY_COLOR', '#424242', 
        'Secondary color for UI theme', NOW(), NOW());

INSERT INTO "master_settings" ("code", "value", "description", "created_at", "updated_at")
VALUES ('SUCCESS_COLOR', '#4CAF50', 
        'Color for success status', NOW(), NOW());

INSERT INTO "master_settings" ("code", "value", "description", "created_at", "updated_at")
VALUES ('WARNING_COLOR', '#FF9800', 
        'Color for warning status', NOW(), NOW());

INSERT INTO "master_settings" ("code", "value", "description", "created_at", "updated_at")
VALUES ('ERROR_COLOR', '#F44336', 
        'Color for error status', NOW(), NOW());

INSERT INTO "master_settings" ("code", "value", "description", "created_at", "updated_at")
VALUES ('INFO_COLOR', '#2196F3', 
        'Color for info status', NOW(), NOW());

-- Report File Export Format Configuration
INSERT INTO "master_settings" ("code", "value", "description", "created_at", "updated_at")
VALUES ('REPORT_FILE_NAME_FORMAT', 'Workload_Report_{date}_{time}', 
        'Format for exported report file name. Available variables: {date}, {time}, {employee}, {project}', NOW(), NOW());

INSERT INTO "master_settings" ("code", "value", "description", "created_at", "updated_at")
VALUES ('REPORT_DATE_FORMAT', 'dd-MM-yyyy', 
        'Date format for report file name (e.g., dd-MM-yyyy, yyyy-MM-dd)', NOW(), NOW());

INSERT INTO "master_settings" ("code", "value", "description", "created_at", "updated_at")
VALUES ('REPORT_TIME_FORMAT', 'HHmmss', 
        'Time format for report file name (e.g., HHmmss, HH-mm-ss)', NOW(), NOW());

INSERT INTO "master_settings" ("code", "value", "description", "created_at", "updated_at")
VALUES ('REPORT_DEFAULT_FORMAT', 'XLSX', 
        'Default export format for reports (XLSX, CSV, PDF)', NOW(), NOW());

-- Workload Calculation Period Configuration
INSERT INTO "master_settings" ("code", "value", "description", "created_at", "updated_at")
VALUES ('WORKLOAD_MONTH_START_DAY', '1', 
        'Day of month when workload calculation period starts (1-28)', NOW(), NOW());

INSERT INTO "master_settings" ("code", "value", "description", "created_at", "updated_at")
VALUES ('WORKLOAD_MONTH_END_DAY', '0', 
        'Day of month when workload calculation period ends (0 = last day of month, 1-28 = specific day)', NOW(), NOW());

INSERT INTO "master_settings" ("code", "value", "description", "created_at", "updated_at")
VALUES ('WORKLOAD_WEEK_START_DAY', 'MONDAY', 
        'First day of week for workload calculation (MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY)', NOW(), NOW());

INSERT INTO "master_settings" ("code", "value", "description", "created_at", "updated_at")
VALUES ('WORKLOAD_CALCULATION_TIMEZONE', 'Asia/Ho_Chi_Minh', 
        'Timezone for workload calculation (e.g., Asia/Ho_Chi_Minh, UTC, America/New_York)', NOW(), NOW());

-- Additional System Configuration
INSERT INTO "master_settings" ("code", "value", "description", "created_at", "updated_at")
VALUES ('SYSTEM_LOCALE', 'vi_VN', 
        'Default system locale (vi_VN, en_US)', NOW(), NOW());

INSERT INTO "master_settings" ("code", "value", "description", "created_at", "updated_at")
VALUES ('MAX_FILE_UPLOAD_SIZE', '10485760', 
        'Maximum file upload size in bytes (default: 10MB)', NOW(), NOW());

INSERT INTO "master_settings" ("code", "value", "description", "created_at", "updated_at")
VALUES ('PAGINATION_DEFAULT_SIZE', '20', 
        'Default number of items per page for pagination', NOW(), NOW());
