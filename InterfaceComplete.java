interface A{
    default void gt(){
        System.out.println("bmw gt");
    }
    
}

public class InterfaceComplete implements A {
    public static void main(String[] args) {
        InterfaceComplete i7 = new InterfaceComplete();
        i7.gt();
    }
}
