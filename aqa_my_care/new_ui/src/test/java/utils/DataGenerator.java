package utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.List;

public abstract class DataGenerator {


    public static List<String> getValid1to40CyrillicTextWithSpacesAndHyphen() {
        return List.of(
                "И",
                "Имяимяимяимяимяимяимяимяимяимяимяимяимяи", "Имяимяимяимяимяимяим", "Им", "Имя имя", "Имя-Имя", "Имяимяимяимяимяимяимяимяимяимяимяимяимя",
                "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ", "абвгдежзийклмнопрстуфхцчшщъыьэюя"
        );
    }


    public static List<String> getInvalidInsuranceStartDate() {
        int currentMonth = Calendar.getInstance().get(Calendar.MONTH) + 1;
        int day = Calendar.getInstance().get(Calendar.DATE);
        int year = Calendar.getInstance().get(Calendar.YEAR);

        String current = String.format("%02d.%02d.%d", day, currentMonth, year);
        //cегодняшняя дата
        String in13Days = String.format("%02d.%02d.%d", day + 13, currentMonth, year);
        //дата менее чем через 2 недели
        String yesterday = String.format("%02d.%02d.%d", day - 1, currentMonth, year);
        //дата ранее чем сегодня

        return List.of(
                current,
                in13Days,
                yesterday
        );
    }
    public static List<String> getValidInsuranceStartDate() {

        LocalDate today = LocalDate.now();
        LocalDate in14Days = today.plusDays(14);
        LocalDate in15Days = today.plusDays(15);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        return List.of(
                in14Days.format(formatter),
                in15Days.format(formatter)
        );
    }

    public static List<String> getInvalidInsuredBirthDayDate() {
        Calendar cal = Calendar.getInstance();
        int month = cal.get(Calendar.MONTH) + 1;
        int day = cal.get(Calendar.DATE);
        int year = cal.get(Calendar.YEAR);
        System.out.println(Calendar.DAY_OF_YEAR);

        // для человека моложе месяца от роду
        int lessThanMonthDay = day;
        int lessThanMonthMonth = month;
        int lessThanMonthYear = year;

        if (day <= 28) {
            lessThanMonthMonth = month - 1;
            if (lessThanMonthMonth == 0) {
                lessThanMonthMonth = 12;
                lessThanMonthYear = year - 1;
            }
            lessThanMonthDay = 28 - day + 1;
        } else {
            lessThanMonthDay = day - 28;
        }

        String lessThanMonth = String.format("%02d.%02d.%d", lessThanMonthDay, lessThanMonthMonth, lessThanMonthYear);

        //  age>=70
        String olderThan70 = String.format("%02d.%02d.%d", day, month, year - 70);


        return List.of(
                lessThanMonth,
                olderThan70
        );
    }

    public static List<String> getValidInsuredBirthDayDate() {
        Calendar cal = Calendar.getInstance();
        int month = cal.get(Calendar.MONTH) + 1;
        int day = cal.get(Calendar.DATE);
        int year = cal.get(Calendar.YEAR);
        System.out.println(Calendar.DAY_OF_YEAR);

        // 18 лет
        String eighteenYearsOld = String.format("%02d.%02d.%d", day, month, year-18);

        // до 70 лет
        String exactly70 = String.format("%02d.%02d.%d", day+1, month, year - 70);


        return List.of(
               eighteenYearsOld,
               exactly70
        );
    }

    public static List<String> getInvalidPassportDate() {
        int currentMonth = Calendar.getInstance().get(Calendar.MONTH) + 1;
        int day = Calendar.getInstance().get(Calendar.DATE);
        int year = Calendar.getInstance().get(Calendar.YEAR);

        String moreThanMaxDay = String.format("%02d.%02d.%d", day + 1, currentMonth, year);
        //дата больше максимальной (сегодняшней) - завтра

        return List.of(
                "31.09.1997",
                moreThanMaxDay
        );
    }
    public static List<String> getValidPassportDate() {
        int currentMonth = Calendar.getInstance().get(Calendar.MONTH) + 1;
        int day = Calendar.getInstance().get(Calendar.DATE);
        int year = Calendar.getInstance().get(Calendar.YEAR);

        String moreThanMaxDay = String.format("%02d.%02d.%d", day + 1, currentMonth, year);
        //дата больше максимальной (сегодняшней)
        String today = String.format("%02d.%02d.%d", day, currentMonth, year);
        return List.of(
                "01.10.1997",
                today
        );
    }

}