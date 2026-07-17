package calendar.service;

import calendar.model.CalendarYear;
import calendar.model.Day;
import calendar.model.Month;
import calendar.util.DateUtils;


public class CalendarFactory {

    public CalendarYear createCalendar(int year) {
        if (year < 1600) {
            throw new IllegalArgumentException("Год должен быть >= 1600");
        }

        boolean isLeap = DateUtils.isLeapYear(year);
        CalendarYear calendar = new CalendarYear(year, isLeap);

        String firstDay = DateUtils.getFirstDayOfWeek(year);
        String[] weekDays = DateUtils.getWeekDays();
        int currentDayIndex = DateUtils.getWeekDayIndex(firstDay);

        for (int month = 1; month <= 12; month++) {
            Month monthObj = buildMonth(month, isLeap, weekDays, currentDayIndex);
            calendar.addMonth(monthObj);
            currentDayIndex = (currentDayIndex + DateUtils.getDaysInMonth(month, isLeap)) % 7;
        }

        return calendar;
    }

    private Month buildMonth(int monthNumber, boolean isLeap, String[] weekDays, int startDayIndex) {
        String monthName = DateUtils.getMonthName(monthNumber);
        int daysInMonth = DateUtils.getDaysInMonth(monthNumber, isLeap);
        Month month = new Month(monthName, daysInMonth);

        int currentIndex = startDayIndex;
        for (int day = 1; day <= daysInMonth; day++) {
            month.addDay(new Day(day, weekDays[currentIndex % 7]));
            currentIndex++;
        }

        return month;
    }
}