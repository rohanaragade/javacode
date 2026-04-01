public class FinallyNotExecute {
    public static void main(String[] args) {
        // System.out.println(100/0);  when excepn raised outside the try block
        try{
            System.out.println(10/0);
        }
        catch(ArithmeticException eq){
            System.out.println("catched");
            System.out.println(eq);
            System.exit(1);
        }
        finally{
            System.out.println("always executed");
        }
        System.out.println("exit");
    }
}

class F1 {
    public static void main(String[] args) {
        System.out.println(10/0);
        try{
            System.out.println(10/2);
        }
        catch(ArithmeticException eq){
            System.out.println("catched");
            System.out.println(eq);
            System.exit(1);
        }
        finally{
            System.out.println("always executed");
        }
        System.out.println("exit");
    }
}