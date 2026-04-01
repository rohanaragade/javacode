class A {
    int a = 4;
}

class B extends A {
    int r = 8;
}

public class Bothcast {
    public static void main(String[] args) {
        B bc = new B();
        System.out.println(bc.a); // simple inheritance
        System.out.println(bc.r);

        // upcasting

        A astin = new B();
        System.out.println(astin.a);
        // System.out.println(astin.r); CE

        // downcasting

        B brocode = (B) astin;
        System.out.println(brocode.a);
        System.out.println(brocode.r);

    }
}
