import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Formating {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();

        System.out.println(today);

        // Localdate to string

        String sdt = today.toString();
        sdt = sdt.replace('-', '/');
        System.out.println(sdt);

        // String to localdate

        String date = "18-09-2016";
        System.out.println(date); 

        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate newdate = LocalDate.parse(date,format);
        System.out.println(newdate);


        // LocalDatetime 

        LocalDateTime rightnow = LocalDateTime.now();
        String conver = rightnow.toString();
        System.out.println(conver.replace('T', ' ')); 

        String dark = "07-05-2025 01:11:11";
        DateTimeFormatter frmt = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        LocalDateTime l2 = LocalDateTime.parse(dark,frmt);
        System.out.println(l2);

        // String to LocalTime

        String  just = "09:25:45";
        DateTimeFormatter chance = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime l1 = LocalTime.parse(just,chance);
        System.out.println(l1);


    }
}
