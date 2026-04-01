public class NestedTry {
    public static void main(String[] args) {
        int[] b = {1,2,34,5}; 
        try{
            System.out.println("try");
            try{
                System.out.println(b[50]);
            }
            catch(ArrayIndexOutOfBoundsException bb){
                System.out.println("array");
                System.out.println(bb);
            }
            System.out.println(10/2);
            System.out.println(10/0);  
        }
        catch(Exception ew){
            System.out.println(ew);
        }
        System.out.println("exit");
    }
}
