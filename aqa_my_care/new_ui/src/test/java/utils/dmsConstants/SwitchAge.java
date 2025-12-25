package utils.dmsConstants;


import java.util.Calendar;


public class SwitchAge  {
        String age = "";
        int day = Calendar.getInstance().get(Calendar.DATE);
        int month = Calendar.getInstance().get(Calendar.MONTH);
        int year = Calendar.getInstance().get(Calendar.YEAR);
        StringBuilder builder = new StringBuilder();

        public String setAge(AgeEnum ageEnum) {
            builder.setLength(0);
            switch (ageEnum) {
                case belowYear:
                    builder.append(day);
                    builder.append(month);
                    builder.append(year);
                    age = builder.toString();
                    break;
                case under18:
                    builder.append(day);
                    builder.append(month);
                    builder.append(year - 17);
                    age = builder.toString();
                    break;
                case over18under49:
                    builder.append(day);
                    builder.append(month);
                    builder.append(year - 30);
                    age = builder.toString();
                    break;
                case over50under59:
                    builder.append(day);
                    builder.append(month);
                    builder.append(year - 55);
                    age = builder.toString();
                    break;
                case over60under69:
                    builder.append(day);
                    builder.append(month);
                    builder.append(year - 65);
                    age = builder.toString();
                    break;
                default:
                    System.out.println("default");
            }
            return age;
        }
}
