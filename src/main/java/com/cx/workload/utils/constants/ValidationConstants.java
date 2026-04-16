package com.cx.workload.utils.constants;

/**
 * Constants for validation rules across the application
 */
public class ValidationConstants {

    private ValidationConstants() {
        // Private constructor to prevent instantiation
    }

    public static class MASTER_SETTING {
        public static final int CODE_MAX_LENGTH = 100;
        public static final int GROUP_CODE_MAX_LENGTH = 100;
        public static final int DESCRIPTION_MAX_LENGTH = 500;
    }

    public static class EMPLOYEE {
        public static final int FULLNAME_MAX_LENGTH = 255;
    }

    public static class POSITION {
        public static final int NAME_MAX_LENGTH = 255;
        public static final int CODE_MAX_LENGTH = 50;
    }

    public static class TEAM {
        public static final int NAME_MAX_LENGTH = 255;
        public static final int CODE_MAX_LENGTH = 50;
        public static final int DESCRIPTION_MAX_LENGTH = 500;
    }

    public static class USER {
        public static final int USERNAME_MIN_LENGTH = 3;
        public static final int USERNAME_MAX_LENGTH = 50;
        public static final int PASSWORD_MIN_LENGTH = 6;
        public static final int PASSWORD_MAX_LENGTH = 255;
        public static final int FULLNAME_MAX_LENGTH = 50;
    }

    public static class ROLE {
        public static final int NAME_MAX_LENGTH = 100;
        public static final int CODE_MAX_LENGTH = 50;
    }

}
