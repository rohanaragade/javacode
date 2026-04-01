class Multipleclass {
    static int a = 7;

    static void staticmethod() {
        System.out.println("value of stat: " + a);
    }

    int b = 8;

    void nonstaticmethod() {
        System.out.println("value of non-stat: " + b);
        // System.out.println(y);
    }

}

public class AllVar {
    static char x = 'a';

    static void statinclass() {
        System.out.println("stat in class: " + x);

        System.out.println("stat-in-stat: " + AllVar.x);
        System.out.println("stat-from-other-stat: " + Multipleclass.a);

        Multipleclass veere = new Multipleclass();
        System.out.println("non-static-in-static: "+veere.b);
    }

    char y = 'b';

    void nonstatinclass() {
        System.out.println("non-stat in class: " + y);

        Multipleclass mp = new Multipleclass();
        System.out.println("non-static-from-other-non-static: "+mp.b);
        // System.out.println(b);


        System.out.println("static-in-non-static: "+x);
        System.out.println("static-in-non-static-from-another-class: "+Multipleclass.a);
    }

    public static void main(String[] args) {
        System.out.println(x);
        statinclass();
        System.out.println(Multipleclass.a);
        Multipleclass.staticmethod();

        AllVar aa = new AllVar();
        System.out.println(aa.y);
        aa.nonstatinclass();

        Multipleclass ml = new Multipleclass();
        System.out.println(ml.b);
        ml.nonstaticmethod();
        

    }

}
