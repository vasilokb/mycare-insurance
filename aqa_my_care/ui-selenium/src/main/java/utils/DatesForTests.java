package utils;

import lombok.Getter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DatesForTests {

    @Getter
    public static String formattedDate;
    @Getter
    public static String formattedNextDate;

    public String getCurrentDate() {
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        String dateString = currentDate.format(formatter);
        formattedDate = dateString.replace(".","");
        return formattedDate;
    }

    public String getNextWeekDate() {
        LocalDate currentDate = LocalDate.now();
        LocalDate nextWeekDate = currentDate.plusWeeks(1);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        String nextDateString = nextWeekDate.format(formatter);
        formattedNextDate = nextDateString.replace(".","");
        return formattedNextDate;
    }
}