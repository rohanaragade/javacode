class A{
    A(){
        System.out.println("Hello Moto");
    }
    void m1(){
        System.out.println("ree");
    }
}

class B extends A{
    B(){
        // super(); by default it present at top of constructor and calls parent const
        System.out.println("Hello Apple");
        // super();  super() cant be last , its always 1st statement in constructor
    }

    void m1(){
        super.m1();
        System.out.println("whats");
    }
    
}


public class SuperConst {
    public static void main(String[] args) {
        B bomb = new B();
        bomb.m1();
    }
}


// this() => calls the another const within same class
// super() => calls the parent class const

// When a child class object is created, first parent constructor runs, then child’s.

// This is because Java automatically adds super(); (call to parent constructor) at the beginning of child constructor.

// So:

// First constructor of A prints → "Hello Moto".

// Then constructor of B prints → "Hello Apple".

// Even if you don’t write super(); inside B(), Java automatically calls the parent constructor before child’s constructor.