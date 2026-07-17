package calendar.model;

import java.util.ArrayList;
import java.util.List;

public class Month {
    private final String name;
    private final int daysCount;
    private final List<Day> days;

    public Month(String name, int daysCount) {
        this.name = name;
        this.daysCount = daysCount;
        this.days = new ArrayList<>();
    }

    public void addDay(Day day) {
        days.add(day);
    }

    public String getName() {
        return name;
    }

    public int getDaysCount() {
        return daysCount;
    }

    public List<Day> getDays() {
        return new ArrayList<>(days);
    }

    public Day getDay(int index) {
        return days.get(index);
    }

}