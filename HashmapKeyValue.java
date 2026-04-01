import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

public class HashmapKeyValue {
    public static void main(String[] args) {
        HashMap h = new HashMap();
        h.put(101,'A');
        h.put(202,'B');
        h.put(303,'C');

        System.out.println(h);

        System.out.println(h.get(202));

        Set s = h.keySet();
        System.out.println(s);

        Collection c = h.values();
        System.out.println(c);

        System.out.println(h.size());
        System.out.println(h.remove(303));
        System.out.println(h.containsKey(303));

    }
}
