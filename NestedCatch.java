
public class NestedCatch {
    public static void main(String[] args) {
        int[] as = { 1, 2, 3, 5, 6 };
        try {
            System.out.println("try");
            System.out.println(10 / 0);
        } catch (ArithmeticException ae) {
            System.out.println(ae);
            try {
                System.out.println(as[20]);
            } catch (ArrayIndexOutOfBoundsException bb) {
                System.out.println("in catch");
                System.out.println(bb);
            }
        }
        System.out.println("exit");
    }
}
