class A{
    int a=8;
}

class B extends A{
    int b=5;
}

class C extends B{
    int c=9;
}

public class MultiInUPDOWN {
    public static void main(String[] args) {

        // upcast

        A adult = new C();
        System.out.println(adult.a);

        B bre = new C();
        System.out.println(bre.b);
        System.out.println(bre.a);

        A and = new B();
        System.out.println(and.a);

        // downcast

        C cell =(C) adult;
        System.out.println(cell.a);
        System.out.println(cell.b);
        System.out.println(cell.c);

        B brat = (B) and;
        System.out.println(brat.a);
        System.out.println(brat.b);
        // System.out.println(brat.c); CE

        C centhol = (C) bre;
        System.out.println(centhol.a);
        System.out.println(centhol.b);
        System.out.println(centhol.c);

      

    }
}
