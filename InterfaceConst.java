interface A {
    void show();

    static void z3(){
        System.out.println("hii");
    }

    // const,static & non static block not part of interface

    // A(){
    // System.out.println("hii");
    // }

    // {
    // System.out.println("rock");
    // }

    // static{
    // System.out.println("get");
    // }
}

class B implements A {
    public void show() {
        System.out.println("constructor not part of interface");
    }

    B() {
        System.out.println("hee");
    }
}

public class InterfaceConst {
    public static void main(String[] args) {
        B basalt = new B();
        basalt.show();
        A.z3();
    }
}
