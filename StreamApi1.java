import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamApi1 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10,30,15,25,77,50,7,20);
        System.out.println(numbers);
        System.out.println("-----------");

        List<Integer> even = numbers.stream()   // used to start the stream
                                .filter(n->{return n%2 == 0;}) // used to filter the data
                                .map(n->n+10)   // used to modify a data
                                .sorted((c1,c2)->c2-c1) // used for sorting
                                .collect(Collectors.toList()); //  used to collect the data
        
        System.out.println(even); 
        System.out.println(numbers);
        System.out.println("---------------------------------------------------------");

        List<String> names = Arrays.asList("Rohan","Mayur","Rishi","Aniket","Yonex","Sarvesh","Rahul","Riya");
        System.out.println(names);

        List<String> result = names.stream()
                                .filter(n->n.startsWith("R"))
                                .map(String ::toUpperCase)
                                .sorted()
                                .collect(Collectors.toList());

        System.out.println(result);
        System.out.println(names);


    }

}
