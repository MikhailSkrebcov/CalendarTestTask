import calendar.model.CalendarYear;
import calendar.service.CalendarFactory;
import calendar.service.CalendarPrinter;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите год (после 1600): ");

        int year;
        try {
            year = scanner.nextInt();
        } catch (Exception e) {
            System.out.println("Ошибка: нужно ввести целое число!");
            return;
        }

        if (year < 1600) {
            System.out.println("Ошибка: год должен быть после 1600!");
            return;
        }

        CalendarFactory factory = new CalendarFactory();
        CalendarYear calendar = factory.createCalendar(year);

        CalendarPrinter printer = new CalendarPrinter();
        printer.print(calendar);

        scanner.close();
    }
}