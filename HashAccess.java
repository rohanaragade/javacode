import java.util.HashSet;
import java.util.Iterator;

public class HashAccess {
    public static void main(String[] args) {
        HashSet s1 = new HashSet<>();
        s1.add(10);
        s1.add(20);
        s1.add(5);
        s1.add(15);

        System.out.println(s1);

        Iterator i1 = s1.iterator();
        while (i1.hasNext()) {
            Integer aa =(Integer)i1.next();
            System.out.println(aa);
        }

    }
}
