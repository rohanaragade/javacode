import java.util.stream.Stream;

public class FibbonacciStream {
    public static void main(String[] args) {
        // int arr[] = new int[] { 0, 2, 5, 7 };
        // System.out.println(arr[1]);

        Stream.iterate(new int[]{0,1},fib ->new int[]{fib[1],fib[0]+fib[1]}).map(fib->fib[0]).limit(10).forEach(System.out::println);


    }
}
