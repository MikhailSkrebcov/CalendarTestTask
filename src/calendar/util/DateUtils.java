package calendar.util;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class DateUtils {

    private static final String[] WEEK_DAYS = {"ПН", "ВТ", "СР", "ЧТ", "ПТ", "СБ", "ВС"};

    private DateUtils() {}

    public static String getFirstDayOfWeek(int year) {
        LocalDate date = LocalDate.of(year, 1, 1);
        DayOfWeek dayOfWeek = date.getDayOfWeek();

        return switch (dayOfWeek) {
            case MONDAY -> "ПН";
            case TUESDAY -> "ВТ";
            case WEDNESDAY -> "СР";
            case THURSDAY -> "ЧТ";
            case FRIDAY -> "ПТ";
            case SATURDAY -> "СБ";
            case SUNDAY -> "ВС";
        };
    }

    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        }
        if (year % 100 == 0) {
            return false;
        }
        return year % 4 == 0;
    }

    public static int getDaysInMonth(int month, boolean isLeap) {
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                return 31;
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                return isLeap ? 29 : 28;
            default:
                throw new IllegalArgumentException("Неверный номер месяца: " + month);
        }
    }

    public static String getMonthName(int month) {
        switch (month) {
            case 1: return "Январь";
            case 2: return "Февраль";
            case 3: return "Март";
            case 4: return "Апрель";
            case 5: return "Май";
            case 6: return "Июнь";
            case 7: return "Июль";
            case 8: return "Август";
            case 9: return "Сентябрь";
            case 10: return "Октябрь";
            case 11: return "Ноябрь";
            case 12: return "Декабрь";
            default:
                throw new IllegalArgumentException("Неверный номер месяца: " + month);
        }
    }

    public static String[] getWeekDays() {
        return WEEK_DAYS;
    }

    public static int getWeekDayIndex(String dayOfWeek) {
        for (int i = 0; i < WEEK_DAYS.length; i++) {
            if (WEEK_DAYS[i].equals(dayOfWeek)) {
                return i;
            }
        }
        return -1;
    }
}