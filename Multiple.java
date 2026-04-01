interface A{
    void m1();
}

interface B{
    void m2();
}

interface C {
    void m1();
}

class D implements A,B,C{
    public void m1(){
        System.out.println("hii");
    }

    public void m2(){
        System.out.println("sport");
    }
}


public class Multiple {
    public static void main(String[] args) {
        D defender = new D();
        defender.m1();
        defender.m2();
    }
}
