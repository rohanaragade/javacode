import java.util.HashSet;
import java.util.Iterator;


class Student{
    int id;
    String name;

    Student(int id,String name){
        this.id = id;
        this.name = name;
    }
}

public class HashSetCustom {
    public static void main(String[] args) {
        HashSet<Student> s1 = new HashSet<Student>();
        s1.add(new Student(5, "Rohan"));
        s1.add(new Student(90, "Aragade"));
        s1.add(new Student(45, "Mayur"));
        s1.add(new Student(30, "Raut"));

       Iterator<Student> i5 = s1.iterator();
        while (i5.hasNext()) {
            Student sp = i5.next();
            System.out.println(sp.id+" - "+sp.name);
        }
    }
}
