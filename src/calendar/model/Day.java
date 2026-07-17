package calendar.model;

public class Day {
    private final int dayOfMonth;
    private final String dayOfWeek;

    public Day(int dayOfMonth, String dayOfWeek) {
        this.dayOfMonth = dayOfMonth;
        this.dayOfWeek = dayOfWeek;
    }

    public int getDayOfMonth() {
        return dayOfMonth;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    @Override
    public String toString() {
        return dayOfMonth + " (" + dayOfWeek + ")";
    }
}