package days;

public class Weekdays {

    public enum Day {
        ONE("Monday"),
        TWO("Tuesday"),
        THREE("Wednesday"),
        FOUR("Thursday"),
        FIVE("Friday"),
        SIX("Saturday"),
        SEVEN("Sunday");

        private final String dayName;

        Day(String dayName) {
            this.dayName = dayName;
        }

        public String getDayName() {
            return dayName;
        }
    }

    public void nameOfDay(String code) {
        try {
            Day day = Day.valueOf(code.toUpperCase());
            System.out.println(day.getDayName());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid code: " + code);
        }
    }

    public void printAllDays() {
        for (Day d : Day.values()) {
            System.out.println(d + " -> " + d.getDayName());
        }
    }

    public static void main(String[] args) {
        Weekdays w = new Weekdays();
        w.nameOfDay("one");
        w.printAllDays();
    }
}