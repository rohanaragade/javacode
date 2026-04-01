class A{
    void play(){
        System.out.println("lets play");
    }

    void m2(){
        System.out.println("hee");
    }
}

class B extends A{
    void play(){
        System.out.println("lets go");
    }

    void m3(){
        System.out.println("ree");
    }
}
public class Overrride {
    public static void main(String[] args) {
        A ass = new B();
        ass.play();

        ass.m2();

        // ass.m3(); CE    only perfoms when its override method

        B baller = (B) ass;
        baller.m3();

    }
}

// so when there is overriding then upcasting and downcasting is not perform.

// but in override , if method is overide then it only run child class method but its not override it will give CE error.