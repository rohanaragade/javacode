public class Stringwtnew {
    public static void main(String[] args) {
        String s1 = new String("Rohan");
        System.out.println(s1);
        String s2 = new String();
        s2 = "Aragade";
        System.out.println(s2);
        System.out.println(s1.concat(s2));

        for(int i =0;i<s1.length();i++){
            System.out.print(s1.charAt(i));
        }
    
    }
}
