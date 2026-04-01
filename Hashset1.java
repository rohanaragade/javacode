// Set is a collection that does NOT allow duplicate elements.
// It implements a real-world mathematical set.
// Unordered collection (except LinkedHashSet and TreeSet)
// methods are non synchronised
// HashSet - Fastest, no order

// iT only use ITEROTOR CURSOR ONLY
// Set does not maintain index, so ListIterator (which needs index) will not work.

// LinkedHashSet - Maintains insertion order

// TreeSet - Sorted order

// Hashset

// Order not maintained

// allow homo and hetro daTA

// duplicates are not allowed

// Fastest set (O(1) operations)

//  Hash table data structure Uses HashMap internally i.e 

// Allows one null element

// cant access element by index (.get())



import java.util.HashSet;

public class Hashset1 {
    public static void main(String[] args) {
        HashSet s1 = new HashSet<>();
        s1.add(10);
        s1.add(20);
        s1.add(5);
        s1.add(15);

        System.out.println(s1);

        s1.add("Cyber");
        s1.add("Alpha");
        s1.add(null);
        s1.add(20);
        s1.add(10);
        s1.add(null);

        System.out.println(s1);

        // add one set to another

        HashSet s = new HashSet<>(s1);
        s.add(100);
        s.add('x');

        System.out.println(s);

        HashSet ss = new HashSet<>();
        ss.addAll(s);
        ss.add("Rohan");

        // ss.get(2);

        System.out.println(ss);

    }
}
