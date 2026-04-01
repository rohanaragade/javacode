
public class Mulicatch {
    public static void main(String[] args) {
         int[] as = {1,2,3,5,6};
        try{
            System.out.println(10/0);
            System.out.println(as[30]); // at one time it genrate only one exception
        }
        catch(ArrayIndexOutOfBoundsException ae){
            System.out.println("brother");
            System.out.println(ae);
        }
        catch(Exception e){
            System.out.println(e);
        }
        System.out.println("exit");
    }
}

// public class Mulicatch {
//     public static void main(String[] args) {
//          int[] as = {1,2,3,5,6};
//         try{
//             System.out.println(10/0);
//             System.out.println(as[30]); // at one time it genrate only one exception
//         }
       
//         catch(Exception e){
//             System.out.println(e);
//         }

//          catch(ArithmeticException ae){
//             System.out.println("brother");
//             System.out.println(ae);
//         }
//         System.out.println("exit");
//     }
// }