import java.util.ArrayList;

public class ArrayListOPn {
    public static void main(String[] args) {
        ArrayList al = new ArrayList<>();
        al.add(10);
        al.add("Cyber");
        al.add("Success");

        System.out.println(al);

        al.add(2, "Pune");
        System.out.println(al);

        System.out.println(al.size());

        al.remove(0);
        System.out.println(al);

        al.add(77);

        System.out.println(al);

        Integer b = 77;

        al.remove(b);

        System.out.println(al);

        al.add(99);
        System.out.println(al);

        System.out.println(al.contains("Rohan"));
        System.out.println(al.contains("Cyber"));
        System.out.println(al.isEmpty());
        al.clear();
        System.out.println(al.isEmpty());

        ArrayList one = new ArrayList();
        one.add(10);
        one.add(20);

        System.out.println(one);

        ArrayList two = new ArrayList();
        two.addAll(one);
        two.add("x");
        two.add("Kolhapur");
        System.out.println(two);

        System.out.println(one.containsAll(two));
        System.out.println(two.containsAll(one));
        two.removeAll(one);
        System.out.println(two);

        System.out.println(two.containsAll(one));

        System.out.println(two);
        two.addAll(one);
        System.out.println(two);

        two.retainAll(one);

        System.out.println(two);
        System.out.println(two.isEmpty());

    }
}
