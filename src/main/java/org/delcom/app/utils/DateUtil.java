package org.delcom.app.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DateUtil {

    private static final Locale INDONESIA = new Locale("id", "ID");
    
    // Format: 30 Desember 2024 13:00
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd MMMM yyyy HH:mm", INDONESIA);

    // Format: 30/12/2024
    private static final DateTimeFormatter SHORT_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static String format(LocalDateTime dateTime) {
        if (dateTime == null) return "-";
        return dateTime.format(FORMATTER);
    }
    
    public static String formatShort(LocalDateTime dateTime) {
        if (dateTime == null) return "-";
        return dateTime.format(SHORT_FORMATTER);
    }
}