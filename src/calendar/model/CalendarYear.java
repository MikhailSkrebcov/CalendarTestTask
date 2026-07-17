package calendar.model;

import java.util.ArrayList;
import java.util.List;

public class CalendarYear {
    private final int year;
    private final boolean isLeap;
    private final List<Month> months;

    public CalendarYear(int year, boolean isLeap) {
        this.year = year;
        this.isLeap = isLeap;
        this.months = new ArrayList<>();
    }

    public void addMonth(Month month) {
        months.add(month);
    }

    public int getYear() {
        return year;
    }

    public boolean isLeap() {
        return isLeap;
    }

    public List<Month> getMonths() {
        return new ArrayList<>(months);
    }

}