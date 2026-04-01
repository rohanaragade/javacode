public class StringToStringb {
    public static void main(String[] args) {
        String str = new String("Ro");
        StringBuffer bb = new StringBuffer(str);  // constructor based approch
        System.out.println(bb);
        System.out.println(bb.reverse());
    }
}
