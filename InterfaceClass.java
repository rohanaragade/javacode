class A{
    interface gturn{
        void z4();
    }
}

public class InterfaceClass implements A.gturn {
    public void z4(){
        System.out.println("bmw z4");
    }
    public static void main(String[] args) {
        InterfaceClass ii = new InterfaceClass();
        ii.z4();
    }
}
