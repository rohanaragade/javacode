
import java.util.function.Consumer;

public class Consumer1 {
    public static void main(String[] args) {
        Consumer<Integer> c1 = (n)->{
            System.out.println("the num is: "+n);
        };

        c1.accept(512);
    }
}

// interface Consumer{
//     void accept(int a);
// }

// public class Consumer1 implements Consumer{
//     public void accept(int a){
//             System.out.println(a);
            
//         }
//     public static void main(String[] args) {
        

//         Consumer aa = new Consumer1();
//         aa.accept(3);
//     }
// }