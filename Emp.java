import java.util.ArrayList;

class Emplo {
    int empid;
    String empname;

    Emplo(int empid, String empname) {
        this.empid = empid;
        this.empname = empname;
    }
}

public class Emp {
    public static void main(String[] args) {
        ArrayList<Emplo> al = new ArrayList<Emplo>();
        al.add(new Emplo(101, "Ro"));  
        al.add(new Emplo(102, "Moo"));
        al.add(new Emplo(103, "Jo"));

        // al.add(100); Invalid

        for (Emplo ee : al) {
            System.out.println(ee.empid + "--" + ee.empname);
        }
    }
}


// import java.util.ArrayList;

// class Emplo {
//     int empid;
//     String empname;

//     Emplo(int empid, String empname) {
//         this.empid = empid;
//         this.empname = empname;
//     }
// }

// public class Emp {
//     public static void main(String[] args) {
//         ArrayList al = new ArrayList();
//         al.add(new Emplo(101, "Ro"));  
//         al.add(new Emplo(102, "Moo"));
//         al.add(new Emplo(103, "Jo"));

//         // al.add(100); Invalid

//         for (Object e : al) {
//             Emplo ee = (Emplo)e;
//             System.out.println(ee.empid + "--" + ee.empname);
//         }
//     }
// }
