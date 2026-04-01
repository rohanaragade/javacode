public class TryNotExcepn {
    public static void main(String[] args) {
        try{
            System.out.println(10/2);
        }

        // System.out.println("bro"); never used stament after try before catch

        catch(ArithmeticException q){
            System.out.println("inside catch");  // catch block never execute
        }
        System.out.println("exit");
    }
}
