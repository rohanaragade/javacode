 class A{
    // final void m1(){
    //     System.out.println("m1 Brabe");
    // }

    void m1(){
        System.out.println("m1 Brabe");
    }
}

class B extends A{
    void m2(){
        System.out.println("m2 brabe");
    }

    // void m1(){
    //     System.out.println("Child"); if m1 is final then cant overridden in B
    // }
}

public class Finalclass {
    public static void main(String[] args) {
        B brabe = new B();
        brabe.m2();
        brabe.m1();
    }
    
}

// cannot inherit the the class which is final

// You wrote final class A.

// A final class cannot be extended (inherited).

// That means no other class can extend A.


// final class → nobody can extend it (it’s the last class in inheritance chain).

// final method → child cannot override it.

// final variable → value cannot be changed.