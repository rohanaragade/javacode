public class Try_Finally {
    public static void main(String[] args) {
        try{
            System.out.println("hee");
            System.out.println(10/2);
            // System.out.println(10/0);  we can use but only when excepn not raised, but when raised we have to use catch to handlde it
        }

        finally{
            System.out.println("execute brother");
        }
        System.out.println("exit");
    }
}
