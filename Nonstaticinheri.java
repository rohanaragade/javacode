class A{
    {
        System.out.println("inside x1 braby");
    }
}

class B extends A{
    B(){
        System.out.println("inside x2 braby");
    }
}


public class Nonstaticinheri {
    public static void main(String[] args) {
        B bob = new B();
    }
}

// Rule in Simple Words:

// Whenever you create a child object: =>

// Parent’s non-static blocks run first.

// Parent’s constructor runs.

// Child’s non-static blocks run.

// Child’s constructor runs.