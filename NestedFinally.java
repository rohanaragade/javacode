public class NestedFinally {
    public static void main(String[] args) {
        int[] ass = {5,6,8,9};
        try{
            System.out.println("try");
            System.out.println(10/0);
        }
        catch(ArithmeticException er){
            System.out.println("catch");
            System.out.println(er);
        }
        finally{
            System.out.println("always");
            try{
                System.out.println("exception in finally");
                System.out.println(ass[100]);
            }
            catch(ArrayIndexOutOfBoundsException abs){
                System.out.println("in catch of finally");
                System.out.println(abs);
            }
        }
        System.out.println("exit");
    }
}
