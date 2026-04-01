import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class ZoneSpecific {
    public static void main(String[] args) {
        ZonedDateTime zdt = ZonedDateTime.now();
        System.out.println(zdt);

        ZoneId india = ZoneId.of("Asia/Calcutta");
        System.out.println(india);
        LocalTime it = LocalTime.now(india);
        System.out.println(it);

        ZoneId japan = ZoneId.of("Asia/Tokyo");
        System.out.println(japan);
        LocalTime jt = LocalTime.now(japan);
        System.out.println(jt);

        System.out.println(jt.isAfter(it));


    }
}
