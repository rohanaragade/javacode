
public class Stringbueqal {
    public static void main(String[] args) {
        StringBuffer sbr = new StringBuffer("fcRoad");
        StringBuffer s1 = new StringBuffer("rest");
        StringBuffer s2 = new StringBuffer("aura");
        StringBuffer s3 = new StringBuffer("rest");

        System.out.println(s1.equals(s2));
        System.out.println(s2.equals(s3));     
        System.out.println(s1.equals(s3));

        // eqals method is not overridden in StringBuffer class so it perfoms tthe refferance comparision .

    }
}
