abstract class Hdfc{
    abstract void chekbalence();
    void chekpin(int pin){
        if(pin == 7778){
            System.out.println("login successfully");
        }
        else{
            System.out.println("enter valid pin to check balence");
        }
    }
}

class HdfcServer extends Hdfc{
    void chekbalence(){
        System.out.println("Check balenece");
    }

    void Availableblaenece(){
        System.out.println("sufficient balence");
    }
}

public class Hdfcreal {
    public static void main(String[] args) {
        HdfcServer hd = new HdfcServer();
        hd.chekpin(7778);
        hd.chekbalence();
        hd.Availableblaenece();

        Hdfc hdr = new HdfcServer();
        hdr.chekbalence();
        hdr.chekpin(5674);
        // hdr.Availableblaenece();

        HdfcServer ss = (HdfcServer) hdr;
        ss.Availableblaenece();
        ss.chekbalence();
        ss.chekpin(7778);

    }
}
