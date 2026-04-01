import java.util.function.Function;
 

public class Functonal1 {
    public static void main(String[] args) {
        Function<Integer,String> f1 = (n)->{
            String s = "the number is: "+n;
            return s;
        };

        String ans = f1.apply(777);
        System.out.println(ans);

        System.out.println("--------------");

        Function<Integer,String> fun = (n)->{
            if(n%2==0){
                return n+" is Even number";
            }else{
                return n+" is Odd number";
            }
        };

        String result = fun.apply(104);
        System.out.println(result);




    }
}
