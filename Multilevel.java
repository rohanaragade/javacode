// In multilevel inheritance, a derived class is created from another derived class and that derived class can be derived from a base class or any other derived class. There can be any number of levels.


class A {
    int a = 6;

    void printa() {
        System.out.println(a);
    }
}

class B extends A {
    float b = 7.7f;

    void printb() {
        System.out.println(b);
    }
}

class C extends B {
    float result;

    void printresult() {
        result = a + b;
        System.out.println(result);
    }
}

public class Multilevel {
    public static void main(String[] args) {
        C ref = new C();
        ref.printresult();
        System.out.println(ref.b);
        ref.printb();
        System.out.println(ref.a);
        ref.printa();
    }
}
