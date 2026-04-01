
// Entry = key - value pair

// We convert a Map to a Set (using keySet() or entrySet()) so that we can iterate over it easily, because Map itself isn’t directly iterable.

// 3. entrySet() gives access to both key and value

// If you want to access both the key and value together,
// you convert the Map to a Set of Entry objects using entrySet().

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashmapCursor {
    public static void main(String[] args) {
        HashMap<Integer, String> hm = new HashMap<Integer, String>();
        hm.put(1, "Rohan");
        hm.put(77, "Aragade");
        hm.put(47, "Cyber");

        System.out.println(hm);
    

        Set ss = hm.entrySet();

        Iterator ii = ss.iterator();

        while (ii.hasNext()) {
            Map.Entry me = (Map.Entry) ii.next();
            System.out.println(me.getKey() + " - " + me.getValue());
        }

    }
}
