package calendar.service;

import calendar.model.CalendarYear;
import calendar.model.Day;
import calendar.model.Month;
import calendar.util.DateUtils;

public class CalendarPrinter {

    public void print(CalendarYear calendar) {
        printHeader(calendar);

        for (Month month : calendar.getMonths()) {
            printMonth(month);
        }
    }

    private void printHeader(CalendarYear calendar) {
        System.out.println("=".repeat(50));
        System.out.println("          Календарь на " + calendar.getYear() + " год");
        System.out.println("Тип: " + (calendar.isLeap() ? "Високосный" : "Обычный"));
        System.out.println("=".repeat(50));
        System.out.println();
    }

    private void printMonth(Month month) {
        System.out.println("  " + month.getName() + " (" + month.getDaysCount() + " дней)");
        System.out.println("  ПН  ВТ  СР  ЧТ  ПТ  СБ  ВС");

        String firstDayOfWeek = month.getDay(0).getDayOfWeek();
        int offset = DateUtils.getWeekDayIndex(firstDayOfWeek);

        for (int i = 0; i < offset; i++) {
            System.out.print("     ");
        }

        int dayCounter = 0;
        for (Day day : month.getDays()) {
            System.out.printf(" %2d ", day.getDayOfMonth());
            dayCounter++;

            if ((offset + dayCounter) % 7 == 0) {
                System.out.println();
            }
        }

        if ((offset + dayCounter) % 7 != 0) {
            System.out.println();
        }

        System.out.println();
    }
}