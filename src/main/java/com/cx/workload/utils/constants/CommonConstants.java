package com.cx.workload.utils.constants;

public class CommonConstants {

    private CommonConstants() {
    }

    public static class DateTime {
        public static final String DATE_FORMAT = "dd/MM/yyyy";
        public static final String TIME_FORMAT = "HH:mm";
        public static final String MONTH_YEAR_FORMATTER = "MM/yyyy";
        public static final String DATETIME_FORMAT = "dd-MM-yyyy HH:mm:ss";
    }

    public static class Status {
        public static final String SUCCESS = "SUCCESS";
        public static final String COMPLETED = "COMPLETED";
    }

    public static class Data {
        public static final int STR_LENGTH_DEFAULT = 255;
    }

    public static class Character {
        public static final String SEPARATOR_COMMA = ",";
    }

    public static class DateToShow {
        public static final int WEEKS_TO_SHOW = 4;
        public static final int MONTHS_TO_SHOW = 12;
        public static final int DAYS_TO_SHOW = 7;
    }

    public static class MasterData {
        public static final String TECH = "TECH";
        public static final String LANG = "LANG";
        public static final String WORK_MODEL_REMOTE = "REMOTE";
    }

    public static class Text {
        public static final String ROW = "row";
    }


}