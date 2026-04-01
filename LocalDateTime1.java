import java.time.LocalDateTime;

public class LocalDateTime1 {
    public static void main(String[] args) {
        LocalDateTime ldt = LocalDateTime.now();
        System.out.println(ldt);

        System.out.println(ldt.plusMonths(12));
        System.out.println(ldt.plusYears(4));
        System.out.println(ldt.plusHours(5));
    }
}
