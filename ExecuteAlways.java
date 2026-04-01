public class ExecuteAlways {
    public static void main(String[] args) {
        try{
            System.out.println("hello");
            System.out.println(10/0);
        }
        // catch(ArithmeticException we){
        //     System.out.println("catch");
        //     System.out.println(we);
        // }

        catch(ArrayIndexOutOfBoundsException we){
            System.out.println("catch");          
            System.out.println(we);   
            // if i catch diff expn then also finaly executed
        }
        
        finally{
            System.out.println("Always Executed");
        }
        System.out.println("exit");
    }
}

class ExecuteAlwaysEven {
    public static void main(String[] args) {
        try{
            System.out.println("hello");
            System.out.println(10/0);
        }
        catch(NullPointerException we){      //alws execute final even if catch diff excepn
            System.out.println("catch");
            System.out.println(we);
        }
        finally{
            System.out.println("Always Executed");
        }
        System.out.println("exit");
    }
}
