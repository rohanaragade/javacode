
import java.util.ArrayList;

class Emp {
    int empid;
    String empname;

    Emp(int empid, String empname) {
        this.empid = empid;
        this.empname = empname;
    }
}

public class Employee {
    public static void main(String[] args) {
        Emp e1 = new Emp(101, "Ro");
        Emp e2 = new Emp(102, "Mo");
        Emp e3 = new Emp(103, "Jo");

        ArrayList al = new ArrayList();
        al.add(e1);
        al.add(e2);
        al.add(e3);

        // al.add(new Emp(101, "Ro"));   Another way to add 
        // al.add(new Emp(102, "Moo"));
        // al.add(new Emp(103, "Jo"));



        for (Object o : al) {
            Emp ee = (Emp) o;
            System.out.println(ee.empid + "--" + ee.empname);
        }
    }
}
