// public class Dividezero {
//     public static void main(String[] args) {
//         System.out.println("hello");
//         System.out.println(10/0);       //  leaves abnormal termination
//         System.out.println("exit");
//     }
// }

class Dividezero{
    public static void main(String[] args) {
        System.out.println("hee");
        try{
            System.out.println("rohan");
            System.out.println(10/0);
        }
        catch(ArithmeticException e){
            System.out.println("inside the catch block");
            System.out.println(e);
        }
        System.out.println("exit");
    }
}