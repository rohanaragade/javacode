import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CollectionApi {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(45, 15, 7, 30, 80, 20);
        int summ = 0;
        for (Integer n : numbers) {
            summ += n;
        }
        System.out.println(summ);

        System.out.println("----------------------------------------------------");

        System.out.println("Sum of Numbers");

        int toatl = numbers.stream()
                .filter(n -> n % 2 == 0)
                .reduce(0, (sum, n) -> { return sum + n;}); // Bifun interface
        System.out.println(toatl); // it takes two para inital value and apply method

        int prod = numbers.stream().reduce(1, (produc, n) -> produc * n);
        System.out.println(prod);

        System.out.println("----------------------------------------------------");

        int result = numbers.stream().collect(Collectors.summingInt(n -> n));
        System.out.println(result);

        double avg = numbers.stream().collect(Collectors.averagingInt(n -> n));
        System.out.println(avg);

        System.out.println("----------------------------------------------------");

        System.out.println("Maximum and Minimun");

        int max_num = numbers.stream().max((c1, c2) -> c1 - c2).get();
        System.out.println(max_num);

        int min_num = numbers.stream().min((c1, c2) -> c1 - c2).get();
        System.out.println(min_num);

        System.out.println("----------------------------------------------------");

        System.out.println("Iteration or Looping");

        Stream.iterate(1,n->n+1).limit(5).forEach(System.out:: println);
        

        Stream.iterate(1, n -> n + 1).filter(n -> n % 3 != 0).map(n -> n * 7).limit(10).forEach(System.out::println); // print 7 tables

    }
}
