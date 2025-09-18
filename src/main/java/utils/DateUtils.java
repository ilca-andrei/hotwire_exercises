package utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateUtils {

    public static String getOffsetDate(int offsetDays) {
        LocalDate date = LocalDate.now().plusDays(offsetDays);
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        return dateFormatter.format(date);
    }
}
