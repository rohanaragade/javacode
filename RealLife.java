abstract class Sweegy{
    abstract void food();
    abstract void grosery();
    abstract void essentials();
}

abstract class SweegyFood extends Sweegy{
    void food(){
        System.out.println("food is ready");
    }
}

abstract class SweegyGrosery extends SweegyFood{
    void grosery(){
        System.out.println("grosery is ready");
    }
}

class SweegyEssentials extends SweegyGrosery{
    void essentials(){
        System.out.println(" all ready");
    }
}


public class RealLife {
    public static void main(String[] args) {
        SweegyEssentials ss = new SweegyEssentials();
        ss.food();
        ss.grosery();
        ss.essentials();
    }
}
