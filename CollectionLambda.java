import java.util.ArrayList;
import java.util.List;

public class CollectionLambda {
    public static void main(String[] args) {
        List<String> sport = new ArrayList<String>();
        sport.add("Cricket");
        sport.add("Football");
        sport.add("Hockey");
        sport.add("Kabbadii");

        for (String ss : sport) {
            System.out.println(ss);
        }
        System.out.println("------------------");
        sport.forEach(name ->{System.out.println(name);});

    }
}
