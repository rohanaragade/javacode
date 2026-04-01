class A{
    {
        System.out.println("inside x3 braby");
    }
    A(){
        System.out.println("inside A contructor braby");
    }
}

class B extends A{
    {
        System.out.println("non -static block -Child");
    }
    B(){
        System.out.println("inside x5 braby");
    }
}


public class NonstaticBoth {
    public static void main(String[] args) {
        B bro = new B();
    }
}

// 👉 Rule of Thumb: Parent finishes its setup completely (blocks + constructor) before the child starts its own setup.

// Rule in Simple Words:

// Whenever you create a child object:  =>

// Parent’s non-static blocks run first.

// Parent’s constructor runs.

// Child’s non-static blocks run.

// Child’s constructor runs.

// Simple Rule:

// Parent always runs first (non-static → constructor).

// Then Child runs (non-static → constructor).