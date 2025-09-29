package com.taskmanager.personal_task_manager.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;

public class DateValidator {

    private static final List<String> SUPPORTED_FORMATS = Arrays.asList(
            "yyyy-MM-dd HH:mm",
            "yyyy-MM-dd",
            "yyyy/MM/dd HH:mm",
            "yyyy/MM/dd",
            "dd-MM-yyyy HH:mm",
            "dd-MM-yyyy"
    );

    public static LocalDateTime parseDate(String dateString) {
        for (String format : SUPPORTED_FORMATS) {
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
                if (format.contains("HH")) {
                    return LocalDateTime.parse(dateString, formatter);
                } else {
                    return LocalDateTime.parse(dateString + " 00:00", DateTimeFormatter.ofPattern(format + " HH:mm"));
                }
            } catch (DateTimeParseException ignored) {
                
            }
        }
        throw new DateTimeParseException("Unsupported date format: " + dateString, dateString, 0);
    }

    public static boolean isValidFutureDate(LocalDateTime date) {
        return date != null && date.isAfter(LocalDateTime.now());
    }
}
