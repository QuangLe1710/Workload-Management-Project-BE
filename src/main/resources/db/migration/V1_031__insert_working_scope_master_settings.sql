-- Insert working scope data for each project role into master_settings
-- group_code = role-based working scope identifier
-- code = specific working scope item
-- value = description of the working scope

-- Br.SE Working Scope
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('BRSE_WORKING_SCOPE', 'CLIENT_COMMUNICATION', 'Client communication', 'Br.SE - Client communication scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('BRSE_WORKING_SCOPE', 'REQUIREMENT_ANALYSIS', 'Requirement analysis', 'Br.SE - Requirement analysis scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('BRSE_WORKING_SCOPE', 'CHANGE_MANAGEMENT', 'Change management', 'Br.SE - Change management scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('BRSE_WORKING_SCOPE', 'UAT_SUPPORT', 'UAT support', 'Br.SE - UAT support scope', NOW(), NOW());

-- FE Working Scope
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('FE_WORKING_SCOPE', 'UI_DEVELOPMENT', 'UI development', 'FE - UI development scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('FE_WORKING_SCOPE', 'PERFORMANCE_OPTIMIZATION', 'Performance optimization', 'FE - Performance optimization scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('FE_WORKING_SCOPE', 'API_INTEGRATION', 'API integration', 'FE - API integration scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('FE_WORKING_SCOPE', 'ACCESSIBILITY', 'Accessibility', 'FE - Accessibility scope', NOW(), NOW());

-- BE Working Scope
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('BE_WORKING_SCOPE', 'API_DEVELOPMENT', 'API development', 'BE - API development scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('BE_WORKING_SCOPE', 'DATABASE_MANAGEMENT', 'Database management', 'BE - Database management scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('BE_WORKING_SCOPE', 'SECURITY', 'Security', 'BE - Security scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('BE_WORKING_SCOPE', 'SYSTEM_INTEGRATION', 'System integration', 'BE - System integration scope', NOW(), NOW());

-- FS (Full Stack) Working Scope
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('FS_WORKING_SCOPE', 'END_TO_END_FEATURES', 'End-to-end features', 'FS - End-to-end features scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('FS_WORKING_SCOPE', 'UI_API_DB', 'UI + API + DB', 'FS - UI + API + DB scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('FS_WORKING_SCOPE', 'DEBUGGING', 'Debugging', 'FS - Debugging scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('FS_WORKING_SCOPE', 'E2E_TESTING', 'E2E testing', 'FS - E2E testing scope', NOW(), NOW());

-- Cloud Working Scope
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('CLOUD_WORKING_SCOPE', 'CLOUD_INFRASTRUCTURE', 'Cloud infrastructure', 'Cloud - Cloud infrastructure scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('CLOUD_WORKING_SCOPE', 'IAC', 'IaC', 'Cloud - Infrastructure as Code scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('CLOUD_WORKING_SCOPE', 'COST_OPTIMIZATION', 'Cost optimization', 'Cloud - Cost optimization scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('CLOUD_WORKING_SCOPE', 'MONITORING', 'Monitoring', 'Cloud - Monitoring scope', NOW(), NOW());

-- SAP Working Scope
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('SAP_WORKING_SCOPE', 'SAP_CONFIGURATION', 'SAP configuration', 'SAP - SAP configuration scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('SAP_WORKING_SCOPE', 'BUSINESS_PROCESS', 'Business process', 'SAP - Business process scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('SAP_WORKING_SCOPE', 'INTEGRATION', 'Integration', 'SAP - Integration scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('SAP_WORKING_SCOPE', 'GO_LIVE_SUPPORT', 'Go-live support', 'SAP - Go-live support scope', NOW(), NOW());

-- Network Working Scope
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('NETWORK_WORKING_SCOPE', 'NETWORK_DESIGN', 'Network design', 'Network - Network design scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('NETWORK_WORKING_SCOPE', 'ROUTER_FIREWALL_CONFIG', 'Router/firewall config', 'Network - Router/firewall configuration scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('NETWORK_WORKING_SCOPE', 'SECURITY', 'Security', 'Network - Security scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('NETWORK_WORKING_SCOPE', 'TROUBLESHOOTING', 'Troubleshooting', 'Network - Troubleshooting scope', NOW(), NOW());

-- Mobile Working Scope
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('MOBILE_WORKING_SCOPE', 'IOS_ANDROID_APPS', 'iOS/Android apps', 'Mobile - iOS/Android apps scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('MOBILE_WORKING_SCOPE', 'PERFORMANCE_UX', 'Performance & UX', 'Mobile - Performance & UX scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('MOBILE_WORKING_SCOPE', 'API_SDK_INTEGRATION', 'API/SDK integration', 'Mobile - API/SDK integration scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('MOBILE_WORKING_SCOPE', 'STORE_COMPLIANCE', 'Store compliance', 'Mobile - Store compliance scope', NOW(), NOW());

-- DevOps Working Scope
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('DEVOPS_WORKING_SCOPE', 'CI_CD_PIPELINES', 'CI/CD pipelines', 'DevOps - CI/CD pipelines scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('DEVOPS_WORKING_SCOPE', 'DEPLOYMENT_AUTOMATION', 'Deployment automation', 'DevOps - Deployment automation scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('DEVOPS_WORKING_SCOPE', 'MONITORING', 'Monitoring', 'DevOps - Monitoring scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('DEVOPS_WORKING_SCOPE', 'INFRASTRUCTURE', 'Infrastructure', 'DevOps - Infrastructure scope', NOW(), NOW());

-- PM Working Scope
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('PM_WORKING_SCOPE', 'PLANNING', 'Planning', 'PM - Planning scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('PM_WORKING_SCOPE', 'BUDGET_RESOURCES', 'Budget & resources', 'PM - Budget & resources scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('PM_WORKING_SCOPE', 'RISK_MANAGEMENT', 'Risk management', 'PM - Risk management scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('PM_WORKING_SCOPE', 'REPORTING', 'Reporting', 'PM - Reporting scope', NOW(), NOW());

-- UI/UX Working Scope
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('UIUX_WORKING_SCOPE', 'UI_DESIGN', 'UI design', 'UI/UX - UI design scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('UIUX_WORKING_SCOPE', 'UX_RESEARCH', 'UX research', 'UI/UX - UX research scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('UIUX_WORKING_SCOPE', 'WIREFRAMES', 'Wireframes', 'UI/UX - Wireframes scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('UIUX_WORKING_SCOPE', 'USABILITY_TESTING', 'Usability testing', 'UI/UX - Usability testing scope', NOW(), NOW());

-- Blockchain Working Scope
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('BLOCKCHAIN_WORKING_SCOPE', 'SMART_CONTRACTS', 'Smart contracts', 'Blockchain - Smart contracts scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('BLOCKCHAIN_WORKING_SCOPE', 'BLOCKCHAIN_ARCHITECTURE', 'Blockchain architecture', 'Blockchain - Blockchain architecture scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('BLOCKCHAIN_WORKING_SCOPE', 'INTEGRATION', 'Integration', 'Blockchain - Integration scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('BLOCKCHAIN_WORKING_SCOPE', 'SECURITY_AUDIT', 'Security audit', 'Blockchain - Security audit scope', NOW(), NOW());

-- CDS Working Scope
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('CDS_WORKING_SCOPE', 'CDN_MANAGEMENT', 'CDN management', 'CDS - CDN management scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('CDS_WORKING_SCOPE', 'CACHE_RULES', 'Cache rules', 'CDS - Cache rules scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('CDS_WORKING_SCOPE', 'PERFORMANCE_MONITORING', 'Performance monitoring', 'CDS - Performance monitoring scope', NOW(), NOW());

-- QA Working Scope
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('QA_WORKING_SCOPE', 'TEST_PLANNING', 'Test planning', 'QA - Test planning scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('QA_WORKING_SCOPE', 'MANUAL_AUTOMATION', 'Manual & automation', 'QA - Manual & automation testing scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('QA_WORKING_SCOPE', 'BUG_TRACKING', 'Bug tracking', 'QA - Bug tracking scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('QA_WORKING_SCOPE', 'QUALITY_ASSURANCE', 'Quality assurance', 'QA - Quality assurance scope', NOW(), NOW());

-- 3D Simulation Working Scope
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('3D_SIMULATION_WORKING_SCOPE', '3D_MODELING', '3D modeling', '3D Simulation - 3D modeling scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('3D_SIMULATION_WORKING_SCOPE', 'SIMULATION_ENGINE', 'Simulation engine', '3D Simulation - Simulation engine scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('3D_SIMULATION_WORKING_SCOPE', 'PERFORMANCE_TUNING', 'Performance tuning', '3D Simulation - Performance tuning scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('3D_SIMULATION_WORKING_SCOPE', 'TESTING', 'Testing', '3D Simulation - Testing scope', NOW(), NOW());

-- Data Engineer Working Scope
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('DATA_ENGINEER_WORKING_SCOPE', 'ETL_PIPELINES', 'ETL pipelines', 'Data Engineer - ETL pipelines scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('DATA_ENGINEER_WORKING_SCOPE', 'DATA_WAREHOUSE', 'Data warehouse', 'Data Engineer - Data warehouse scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('DATA_ENGINEER_WORKING_SCOPE', 'DATA_QUALITY', 'Data quality', 'Data Engineer - Data quality scope', NOW(), NOW());

-- DBA Working Scope
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('DBA_WORKING_SCOPE', 'DATABASE_OPTIMIZATION', 'Database optimization', 'DBA - Database optimization scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('DBA_WORKING_SCOPE', 'BACKUP_RESTORE', 'Backup & restore', 'DBA - Backup & restore scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('DBA_WORKING_SCOPE', 'SECURITY', 'Security', 'DBA - Security scope', NOW(), NOW());

-- Publishing, CSS Working Scope
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('PUBLISHING_CSS_WORKING_SCOPE', 'WEB_CONTENT', 'Web content', 'Publishing, CSS - Web content scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('PUBLISHING_CSS_WORKING_SCOPE', 'CSS_STYLING', 'CSS styling', 'Publishing, CSS - CSS styling scope', NOW(), NOW());
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('PUBLISHING_CSS_WORKING_SCOPE', 'SEO_ACCESSIBILITY', 'SEO & accessibility', 'Publishing, CSS - SEO & accessibility scope', NOW(), NOW());

-- General / Unassigned Working Scope
INSERT INTO master_settings (group_code, code, value, description, created_at, updated_at)
VALUES ('GENERAL_WORKING_SCOPE', 'KT_OJT', 'KT- OJT', 'General - Knowledge Transfer / On-the-Job Training scope', NOW(), NOW());
