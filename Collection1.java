import java.util.Arrays;
import java.util.List;

public class Collection1 {
    public static void main(String[] args) {
        List<Integer> num = Arrays.asList(23,45,87,56,7);
        
        num.forEach(n->{System.out.println(n);});

        System.out.println("-------");

        num.forEach(System.out :: println);
       
    }
}
