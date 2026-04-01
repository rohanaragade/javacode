class Parent{
     void m5(){
        System.out.println("m5 competition braby");
    }

    static void m3(){
        System.out.println("m340i Braby");
    }
}

class Child extends Parent{
    void m4(){
        System.out.println("m4 competition braby");
    }

    static void m8(){
        System.out.println("m8 Competition Braby");
    }
}


public class SingleIn {
    public static void main(String[] args) {
        Child cc = new Child();
        cc.m4();
        cc.m5();
        cc.m8();

        Child.m8();
        Child.m3();
        // Child.m4(); CE

        Parent pp = new Parent();
        pp.m5();
        // pp.m4(); CE

    }
}
