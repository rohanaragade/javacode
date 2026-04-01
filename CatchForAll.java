
public class CatchForAll {
    public static void main(String[] args) {
        try{
            System.out.println("Kfc");
            System.out.println(10/0);
        }
        catch(Exception ee){
            System.out.println("Handle all type of exception");
            System.out.println(ee); 
        }
        System.out.println("exit");
    }
}
