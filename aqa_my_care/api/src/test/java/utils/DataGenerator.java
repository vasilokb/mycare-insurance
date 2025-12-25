package utils;

import java.time.LocalDate;
import java.util.List;

public class DataGenerator {

    public static List<Object> getInValidIndividualId() {
        return List.of(
                "55658584-0955-4554-9632-565553566665",//одни цифры
                "eeebebee-eebe-eabe-eeee-befcaefecbae",//одни буквы
                "e56@a8b84-09b5-4ab4-963-b6fca3f6cba5",//спецсимвол
                "e56A8b84-09b5-4ab4-963-b6fca3f6cba5",// uppercase
                55658584,//цифры
                "e56b8b8409b54ab49632b6fca3f6cba5", //без дефиса
                "e56b8b8-09b5-4ab4-9632-b6fca3f6cba53", //первый параметр менее 8
                "e56b8b84-09b5-4ab4-9632-b6fca3f6cba5",//первый параметр более 8
                "e56b8b843-09b5-4ab4-9632-b6fca3f6cba5",//второй параметр более 4
                "e56b8b84-09b-4ab4-9632-b6fca3f6cba5",//второй параметр менее 4
                "e56b8b84-09b5-4ab43-9632-b6fca3f6cba5",//третий параметр более 4
                "e56b8b84-09b5-4ab-9632-b6fca3f6cba5",//третий параметр менее 4
                "e56b8b84-09b5-4ab4-9632-b6fca3f6cba5", //четвертый параметр более 4
                "e56b8b84-09b5-4ab4-963-b6fca3f6cba5"//четвертый параметр менее 4
                //  Последовательность шестнадцатеричных цифр в нижнем регистре, разделённых знаками тире на несколько групп, в таком порядке: группа из 8 цифр, за ней три группы из 4 цифр и, затем, группа из 12 цифр, что в сумме составляет 32 цифры.
        );
    }

    public static List<Object> getInValidStartDate() {
        return List.of(
                LocalDate.now().plusDays(1).toString(),
                "2024-31-12",
                "01-01-2024",
                "ffff-ff-ff",
                "2024.31.12"
        );
    }

    public static List<Object> getValidStartDate() {

        return List.of(
                LocalDate.now().toString(),
                LocalDate.now().plusDays(1).toString());
    }

    public static List<Object> getInValidEndDate() {
        return List.of(
                LocalDate.now().plusMonths(1).minusDays(1).toString(),
                "2024-31-12",
                "01-01-2024",
                "ffff-ff-ff",
                "2024.31.12"
        );
    }

    public static List<Object> getValidEndDate() {
        return List.of(
                LocalDate.now().plusMonths(1).toString());
    }
}


