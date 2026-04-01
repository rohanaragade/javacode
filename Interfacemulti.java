interface Bank {
    void banking();

    void finance();

    void insurance();
}

abstract class B implements Bank {
    public void banking() {
        System.out.println("Banking Section");
    }
}

abstract class C extends B {
    public void finance() {
        System.out.println("Finance Section");
    }
}

class D extends C {
    public void insurance() {
        System.out.println("Insurance Section");
    }
}

public class Interfacemulti {
    public static void main(String[] args) {
        D don = new D();
        don.banking();
        don.finance();
        don.insurance();
    }
}
