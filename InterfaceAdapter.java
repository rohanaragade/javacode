interface icici{
    void banking();
    void insurance();
}

class A implements icici{
    public void banking(){

    }

    public void insurance(){

    }
}

class B extends A{
    public void banking(){
        System.out.println("banking section");
    }
}

public class InterfaceAdapter {
    public static void main(String[] args) {
        B aa = new B();
        aa.banking();
        aa.insurance();
    }
}
