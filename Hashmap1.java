
// What is a Map?

// A Map in Java is a part of java collection framwork that stores data in key–value pairs.

// Each key is unique ✅

// Each key maps to exactly one value

// Values can be duplicate

// null values allowed for values but only one allowd for keys otherwise overridden

// What is HASHMAP ?

// A HashMap is a key–value pair–based data structure in Java.

// It implements the Map interface.

// It stores elements in the form of Key and Value pairs.

// It does not maintain order (unordered).

// It does not allow duplicate keys, but values can repeat.

// It allows one null key and multiple null values.

// It is not synchronized (not thread-safe).

import java.util.HashMap;

public class Hashmap1 {
    public static void main(String[] args) {
        HashMap hm = new HashMap();
        hm.put(202, 'y');
        hm.put(101,'a');
        hm.put(209,'z');
        hm.put(11,'b');
        hm.put('x', 45);

        System.out.println(hm);
        hm.put("Cyber","Success");

        System.out.println(hm);

        hm.put(null, true);
        System.out.println(hm);

        hm.put(null, false);
        System.out.println(hm);

        hm.put(111, null);
        System.out.println(hm);

        hm.put(222, null);
        System.out.println(hm);

        hm.put(null, null);
        System.out.println(hm);

        hm.put(222, "rohan");
        System.out.println(hm);

        hm.put(999, "Success");
        System.out.println(hm);

        hm.put(956, 670);
        System.out.println(hm);
        
    }
}
