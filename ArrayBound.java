
public class ArrayBound {
    public static void main(String[] args) {
        int[] a = { 10, 20, 30, 40 };
        try {
            System.out.println("array");
            System.out.println(a[3]);
            System.out.println(a[15]);
            System.out.println("not executed"); // cant use statement after exception
        }
        catch (ArrayIndexOutOfBoundsException aa) {
            System.out.println(a[1]);
            System.out.println(aa);
        }
        System.out.println("exit");
    }
}
