import java.time.LocalDate;

public class Localdate {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        System.out.println(today);
        System.out.println(today.plusDays(1000));
        System.out.println(today.plusMonths(2));
        System.out.println(today.plusWeeks(3));
        System.out.println(today.plusYears(100));
        System.out.println(today.minusDays(16));
        System.out.println(today.minusMonths(1));
        System.out.println(today.minusWeeks(1));
        System.out.println(today.minusYears(25));

        System.out.println("----------------------------------------------------");

        LocalDate random = LocalDate.of(2002, 11, 26);
        System.out.println(random);
        System.out.println(random.isLeapYear());
        System.out.println(random.getEra());
        System.out.println(random.getDayOfYear());
        System.out.println(random.getDayOfMonth());
        System.out.println(random.getMonthValue());
        System.out.println(random.getDayOfWeek());
        System.out.println(random.getYear());


    }
}
