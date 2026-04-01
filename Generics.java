import java.util.ArrayList;

public class Generics {
    public static void main(String[] args) {
        ArrayList<Integer> ii = new ArrayList<Integer>();
        ii.add(100);
        ii.add(200);
        ii.add(300);
        // ii.add("x"); Invalid

        System.out.println(ii);

        for(Integer i9 : ii){
            System.out.println(i9);
        }
    }
}
