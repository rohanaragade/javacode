abstract class A {
    {
        System.out.println("Rendy Orton");
    }
    static {
        System.out.println("always first");
    }

    void m2() {
        System.out.println("m2");
    }
}

class B extends A {
    static {
        System.out.println("always second");
    }
    {
        System.out.println("rest is history");
    }

    B() {
        System.out.println("Hello");
    }

    void m3() {
        System.out.println("m3");
    }
}

public class Abstractnonstat {
    public static void main(String[] args) {
        A aunt = new B();
        aunt.m2();
        // aunt.m3();
    }
}
