interface A{
    int c = 10; // public static final int a = 10;
    
}

public class InterfaceVar {
    public static void main(String[] args) {
        System.out.println(A.c);

        // A.c=100; cannot assign a value to final variable c
        // System.out.println(A.c);
    }
}
