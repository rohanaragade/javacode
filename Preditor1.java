import java.util.function.Predicate;

public class Preditor1 {
    public static void main(String[] args) {
      
        Predicate<Integer> p1 = (age)->{
            if(age >18){
                return true;
            }else{
                return false;
            }
        };
        Boolean b =p1.test(15);
        System.out.println(b);
    }
}
