public class IndependantTry {
    public static void main(String[] args) {
        try{
            System.out.println("hii");  //cant use independant try block always with  catch-finally
            System.out.println(10/0);
        }
    }
}
