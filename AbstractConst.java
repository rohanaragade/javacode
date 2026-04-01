abstract class A{
    int a=90;
    A(){
        System.out.println(a);
    }
    A(float f){
        this();
        System.out.println(f);
    }
}

class B extends A{
    B(){
        this(9);
        System.out.println("hello");
    }
    B(int num){
        super(8.8f);
        System.out.println(num);
    }
}

public class AbstractConst {
    public static void main(String[] args) {
        A banana = new B();
        
    }
}
