import java.util.function.Supplier;

public class Supplier1 {
    public static void main(String[] args) {

        Supplier<String> sup = () -> {
            String s = "Rohan";
            s = s.concat(" Argade");
            return s;
        };
        String result = sup.get();
        System.out.println(result);

    }
}
