
public class CatchDiffExcepn {
    public static void main(String[] args) {
        int a[] = {20,30,40};
        try{
            System.out.println("array");
            System.out.println(a[1]);
            System.out.println(a[5]);
        }
        catch(ArithmeticException ae){
            System.out.println("catch");//leave abnormal termin cause catch differt excep
        }
        System.out.println("exit");
    }
}
