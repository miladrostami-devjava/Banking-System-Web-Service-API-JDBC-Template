package org.jdbctemplate.util;


import java.time.LocalDate;

public final class DateUtils {
    private DateUtils() {}
    public static String toIsoStart(LocalDate date) {
        return date.atStartOfDay().toString();
    }
}
