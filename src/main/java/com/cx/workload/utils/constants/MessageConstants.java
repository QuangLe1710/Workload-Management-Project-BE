package com.cx.workload.utils.constants;

public class MessageConstants {

    private MessageConstants() {
    }

    public record ErrorMessage(int code, String messageCode) {
    }

    public static class DASHBOARD {
        public static final ErrorMessage TIME_RANGE_TOO_LARGE = new ErrorMessage(400, "dashboard.err.time-range-too-large");

    }

    public static class WORKLOADIMPORT {
        // Error Message
        public static final ErrorMessage IMPORT_FAILED = new ErrorMessage(500, "workloadimport.err.import-failed");
        public static final ErrorMessage IMPORT_DATA_NOT_FOUND = new ErrorMessage(400, "workloadimport.err.import-data-not-exist");
        public static final String MISSING_PROJECTS = "workloadimport.err.missing-projects";
        public static final String MISSING_EMPLOYEES = "workloadimport.err.missing-employees";
        public static final String UNKNOWN_PROJECT = "workloadimport.err.unknown-project";
        public static final String ERROR_IMPORT_ROW = "workloadimport.err.error-import-row";

        // Validation Message
        public static final ErrorMessage PIC_COLUMN_EXCEL_FILE_INVALID = new ErrorMessage(400, "workloadimport.err.pic-column-excel-file-invalid");
        public static final ErrorMessage PIC_EMPLOYEE_ID_INVALID = new ErrorMessage(400, "workloadimport.err.pic-employee-id-invalid");
        public static final ErrorMessage VALIDATION_REQUEST_NUMBER_REQUIRED = new ErrorMessage(400, "workloadimport.err.validation-request-number-required");
        public static final ErrorMessage VALIDATION_FILE_IMPORT_EMPTY = new ErrorMessage(400, "workloadimport.err.validation_file_import_empty");
        public static final ErrorMessage FILE_FORMAT_INVALID = new ErrorMessage(400, "workloadimport.err.validation_file_format_invalid");
        public static final ErrorMessage PROJECT_NAME_FORMAT_INVALID = new ErrorMessage(400, "workloadimport.err.project_name_format_invalid");
        public static final String VALIDATION_REQUEST_NUMBER_DUPLICATE = "workloadimport.err.validation-request-number-duplicate";
        public static final String VALIDATION_DATE_FORMAT = "workloadimport.err.validation-date-format";
        public static final String VALIDATION_END_DATE_REQUIRED = "workloadimport.err.validation-end-date-required";


        // Success Message
        public static final String SUCCESS_IMPORT_EXCEL_FILE = "workloadimport.success.success-import-excel-file";
        public static final String SUCCESS_IMPORT_ROW="workloadimport.success.success-import-row";
    }

    public static class EMPLOYEE {
        // Error Message
        public static final ErrorMessage NOT_FOUND = new ErrorMessage(400, "employee.err.not-found");
        public static final ErrorMessage ID_EXISTS = new ErrorMessage(400, "employee.err.id-exists");
        public static final ErrorMessage EMPLOYEE_DEPENDENCIES = new ErrorMessage(400,"employee.err.employee-dependencies");
        public static final String ACTION_CANNOT_UPDATE_ID = "employee.err.action-cannot-update-id";
        public static final String ACTION_CANNOT_DELETE = "employee.err.action-cannot-delete";
        public static final String DEPENDENCY_PROJECT = "employee.err.dependency-project";
        public static final String DEPENDENCY_TASK = "employee.err.dependency-task";
        public static final String DEPENDENCY_TASK_MORE = "employee.err.dependency-task-more";

        // Validation Message
        public static final String VALIDATION_ID_REQUIRED = "employee.validation.id.required";
        public static final String VALIDATION_FULLNAME_REQUIRED = "employee.validation.full-name.required";
        public static final String VALIDATION_FULLNAME_SIZE = "employee.validation.full-name.size";
        public static final String VALIDATION_POSITION_REQUIRED = "employee.validation.position.required";
        public static final String VALIDATION_POSITION_NOT_FOUND = "employee.validation.position.not-exist";
        public static final String VALIDATION_ID_WRONG_FORMAT = "employee.validation.code-invalid";
        public static final String VALIDATION_IMPORT_FAIL = "employee.validation.import-fail";
        public static final ErrorMessage VALIDATION_IMPORT_WRONG_TYPE = new ErrorMessage(400, "file.err.invalid-type");

        // Import Update Warning Messages
        public static final String IMPORT_UPDATE_FULLNAME = "employee.import.update.fullname";
        public static final String IMPORT_UPDATE_POSITION = "employee.import.update.position";

        // Success Message
        public static final String SUCCESS_CREATE_EMPLOYEE = "employee.success.create";
        public static final String SUCCESS_GET_EMPLOYEE = "employee.success.get";
        public static final String SUCCESS_UPDATE_EMPLOYEE = "employee.success.update";
        public static final String SUCCESS_DELETE_EMPLOYEE = "employee.success.delete";
        public static final String SUCCESS_IMPORT_EMPLOYEE = "employee.success.import";

    }

    public static class POSITION {
        public static final ErrorMessage POSITION_NOT_EXIST = new ErrorMessage(404, "position.pos.not-found");
        public static final ErrorMessage POSITION_INVALID = new ErrorMessage(400, "position.pos.invalid");
        public static final ErrorMessage CODE_EXISTS = new ErrorMessage(400, "position.err.code-exists");
        public static final ErrorMessage NAME_EXISTS = new ErrorMessage(400, "position.err.name-exists");

        // Validation messages (used by @NotBlank / @Size / @Pattern annotations on request DTOs)
        public static final String VALIDATION_NAME_REQUIRED = "{position.validation.name.required}";
        public static final String VALIDATION_CODE_REQUIRED = "{position.validation.code.required}";
        public static final String VALIDATION_NAME_SIZE = "{position.validation.name.size}";
        public static final String VALIDATION_CODE_SIZE = "{position.validation.code.size}";
        public static final String VALIDATION_NAME_ENGLISH_ONLY = "{position.validation.name.english-only}";

        // Success messages
        public static final String SUCCESS_CREATE = "position.success.create";
        public static final String SUCCESS_UPDATE = "position.success.update";
        public static final String SUCCESS_DELETE = "position.success.delete";
    }

    public static class AUTHENTICATION {
        public static final ErrorMessage UNAUTHORIZED = new ErrorMessage(401, "authentication.err.unauthorized");
        public static final ErrorMessage BAD_CREDENTIAL = new ErrorMessage(401, "authentication.err.bad-credential");
        public static final ErrorMessage FORBIDDEN = new ErrorMessage(403, "authentication.err.forbidden");
        public static final ErrorMessage USER_IS_TEMPORARILY_LOCKED = new ErrorMessage(401, "authentication.err.user-is-temporarily-locked");
        public static final ErrorMessage PASSWORD_EXPIRED = new ErrorMessage(401, "authentication.err.password-expired");
        public static final ErrorMessage INVALID_REFRESH_TOKEN = new ErrorMessage(403, "authentication.err.invalid-refresh-token");
        public static final ErrorMessage INVALID_PASSWORD = new ErrorMessage(400, "authentication.err.wrong-password");

        // Success messages
        public static final String SUCCESS_LOGIN = "authentication.success.login";
        public static final String SUCCESS_REFRESH = "authentication.success.refresh";
        public static final String SUCCESS_LOGOUT = "authentication.success.logout";
        public static final String SUCCESS_RESET_PASSWORD = "authentication.success.reset-password";
    }

    public static class USER {
        // Error messages
        public static final ErrorMessage NOT_FOUND = new ErrorMessage(404, "user.err.not-found");
        public static final ErrorMessage ROLE_NOT_FOUND = new ErrorMessage(404, "user.err.role-not-found");
        public static final ErrorMessage ACCESS_DENIED = new ErrorMessage(403, "user.err.access-denied");
        public static final ErrorMessage USERNAME_EXISTS = new ErrorMessage(400, "user.err.username-exists");
        public static final ErrorMessage EMAIL_EXISTS = new ErrorMessage(400, "user.err.email-exists");
        public static final ErrorMessage EMPLOYEE_ID_EXISTS = new ErrorMessage(400, "user.err.employee-id-exists");
        public static final ErrorMessage ROLE_ASSIGN_DENIED = new ErrorMessage(403, "user.err.role-assign-denied");
        public static final ErrorMessage LEADER_ROLE_REQUIRED = new ErrorMessage(400, "user.err.leader-role-required");
        public static final ErrorMessage ALREADY_LEADS_TEAM = new ErrorMessage(400, "user.err.already-leads-team");

        // Validation message keys (referenced by Bean Validation annotations or code)
        public static final String VALIDATION_USERNAME_REQUIRED = "user.validation.username.required";
        public static final String VALIDATION_USERNAME_SIZE = "user.validation.username.size";
        public static final String VALIDATION_PASSWORD_REQUIRED = "user.validation.password.required";
        public static final String VALIDATION_PASSWORD_SIZE = "user.validation.password.size";
        public static final String VALIDATION_EMAIL_REQUIRED = "user.validation.email.required";
        public static final String VALIDATION_EMAIL_FORMAT = "user.validation.email.format";
        public static final String VALIDATION_EMAIL_SIZE = "user.validation.email.size";
        public static final String VALIDATION_EMPLOYEE_ID_REQUIRED = "user.validation.employee-id.required";
        public static final String VALIDATION_EMPLOYEE_ID_SIZE = "user.validation.employee-id.size";
        public static final String VALIDATION_FULLNAME_REQUIRED = "user.validation.full-name.required";
        public static final String VALIDATION_FULLNAME_SIZE = "user.validation.full-name.size";
        public static final String VALIDATION_ROLE_ID_REQUIRED = "user.validation.role-id.required";

        // Success messages for CRUD
        public static final String SUCCESS_CREATE = "user.success.create";
        public static final String SUCCESS_GET = "user.success.get";
        public static final String SUCCESS_GET_NON_LEADERS = "user.success.get-non-leaders";
        public static final String SUCCESS_UPDATE = "user.success.update";
        public static final String SUCCESS_DELETE = "user.success.delete";
        public static final String SUCCESS_RESET_PASSWORD = "user.success.reset-password";
    }

    public static class SECURITY {
        public static final ErrorMessage NO_AUTHENTICATED_USER =
                new ErrorMessage(401, "security.err.no-authenticated-user");
        public static final ErrorMessage NO_TEAM =
                new ErrorMessage(403, "security.err.no-team");
        public static final ErrorMessage ACCESS_DENIED_TEAM =
                new ErrorMessage(403, "security.err.access-denied-team");
    }

    public static class API {
        public static final ErrorMessage NOT_FOUND = new ErrorMessage(404, "error.not.found");
    }

    public static class Project {
        public static final ErrorMessage NOT_FOUND = new ErrorMessage(404, "project.err.not-found");
        public static final ErrorMessage CODE_IS_EXISTED = new ErrorMessage(400, "project.err.is-exist");
        public static final ErrorMessage NAME_REQUIRED = new ErrorMessage(400, "project.err.name-empty");
        public static final ErrorMessage TOKEN_REQUIRED = new ErrorMessage(400, "project.err.token-empty");
        public static final ErrorMessage KEY_IS_EXISTED = new ErrorMessage(400, "project.err.key-exist");
        public static final ErrorMessage HAS_LINKED_TASKS = new ErrorMessage(400, "project.err.has-linked-tasks");

        //success message
        public static final String SUCCESS_CREATE = "project.success.create";
        public static final String SUCCESS_ASSIGN = "project.success.assign-employees";
        public static final String SUCCESS_DELETE = "project.success.delete";
        public static final String SUCCESS_UPDATE = "project.success.update";
    }

    public static class Task {

        //success message
        public static final String SUCCESS_CRAWL = "task.success.crawl";
    }

    public static class MASTER_SETTING {
        // Error messages
        public static final ErrorMessage NOT_FOUND_BY_ID = new ErrorMessage(404, "master-setting.err.not-found-by-id");
        public static final ErrorMessage NOT_FOUND_BY_CODE = new ErrorMessage(404, "master-setting.err.not-found-by-code");
        public static final ErrorMessage NOT_FOUND_BY_GROUP_CODE = new ErrorMessage(404, "master-setting.err.not-found-by-group-code");
        public static final ErrorMessage CODE_EXISTS = new ErrorMessage(400, "master-setting.err.code-exists");
        public static final ErrorMessage CODE_NOT_FOUND = new ErrorMessage(404, "master-setting.err.code-not-found");

        // Success messages
        public static final String SUCCESS_CREATE = "master-setting.success.create";
        public static final String SUCCESS_GET = "master-setting.success.get";
        public static final String SUCCESS_GET_BY_GROUP_CODE = "master-setting.success.get-by-group-code";
        public static final String SUCCESS_UPDATE = "master-setting.success.update";
        public static final String SUCCESS_DELETE = "master-setting.success.delete";

        // Validation messages - for Bean Validation annotations (with {})
        public static final String VALIDATION_GROUP_CODE_REQUIRED = "{master-setting.validation.group-code.required}";
        public static final String VALIDATION_GROUP_CODE_SIZE = "{master-setting.validation.group-code.size}";
        public static final String VALIDATION_CODE_REQUIRED = "{master-setting.validation.code.required}";
        public static final String VALIDATION_CODE_SIZE = "{master-setting.validation.code.size}";
        public static final String VALIDATION_VALUE_REQUIRED = "{master-setting.validation.value.required}";
        public static final String VALIDATION_DESCRIPTION_SIZE = "{master-setting.validation.description.size}";
    }

    public static class TEAM {
        // Error messages
        public static final ErrorMessage NOT_FOUND = new ErrorMessage(404, "team.err.not-found");
        public static final ErrorMessage CODE_EXISTS = new ErrorMessage(400, "team.err.code-exists");
        public static final ErrorMessage LEADER_NOT_FOUND = new ErrorMessage(404, "team.err.leader-not-found");
        public static final ErrorMessage LEADER_ALREADY_LEADS = new ErrorMessage(400, "team.err.leader-already-leads");
        public static final ErrorMessage LEADER_NOT_TEAM_LEADER_ROLE = new ErrorMessage(400, "team.err.leader-not-team-leader-role");
        public static final ErrorMessage HAS_LINKED_DATA = new ErrorMessage(400, "team.err.has-linked-data");
        public static final String LINKED_PROJECTS = "team.err.linked-projects";
        public static final String LINKED_EMPLOYEES = "team.err.linked-employees";
        public static final String LINKED_USERS = "team.err.linked-users";

        // Success messages
        public static final String SUCCESS_CREATE = "team.success.create";
        public static final String SUCCESS_GET = "team.success.get";
        public static final String SUCCESS_UPDATE = "team.success.update";
        public static final String SUCCESS_DELETE = "team.success.delete";

        // Validation messages - for Bean Validation annotations (with {})
        public static final String VALIDATION_NAME_REQUIRED = "{team.validation.name.required}";
        public static final String VALIDATION_NAME_SIZE = "{team.validation.name.size}";
        public static final String VALIDATION_CODE_REQUIRED = "{team.validation.code.required}";
        public static final String VALIDATION_CODE_SIZE = "{team.validation.code.size}";
        public static final String VALIDATION_DESCRIPTION_SIZE = "{team.validation.description.size}";
    }

    public static class WORKLOAD_REPORT {
        public static final ErrorMessage NOT_FOUND = new ErrorMessage(404, "workload-report.err.not-found");
        public static final String SUCCESS_GENERATE = "workload-report.success.generate";
        public static final String SUCCESS_EXPORT   = "workload-report.success.export";
    }

    public static class ROLE {
        // Error messages
        public static final ErrorMessage NOT_FOUND = new ErrorMessage(404, "role.err.not-found");
        public static final ErrorMessage CODE_EXISTS = new ErrorMessage(400, "role.err.code-exists");
        public static final ErrorMessage NAME_EXISTS = new ErrorMessage(400, "role.err.name-exists");
        public static final ErrorMessage HAS_LINKED_DATA = new ErrorMessage(400, "role.err.has-linked-data");

        // Success messages
        public static final String SUCCESS_CREATE = "role.success.create";
        public static final String SUCCESS_GET_ALL = "role.success.get-all";
        public static final String SUCCESS_GET = "role.success.get";
        public static final String SUCCESS_UPDATE = "role.success.update";
        public static final String SUCCESS_DELETE = "role.success.delete";

        // Validation messages - for Bean Validation annotations (with {})
        public static final String VALIDATION_NAME_REQUIRED = "{role.validation.name.required}";
        public static final String VALIDATION_NAME_SIZE = "{role.validation.name.size}";
        public static final String VALIDATION_CODE_REQUIRED = "{role.validation.code.required}";
        public static final String VALIDATION_CODE_SIZE = "{role.validation.code.size}";
    }

}
