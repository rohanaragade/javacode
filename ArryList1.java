import java.util.ArrayList;

public class ArryList1 {
    public static void main(String[] args) {
        ArrayList al = new ArrayList<>();
        al.add(100);
        al.add(200);
        al.add(300);
        System.out.println(al);
        al.add('x');
        al.add("rohan");
        al.add(null);
        al.add(200);
        System.out.println(al);

        System.out.println(al.get(2));

        for(int i=0;i<al.size();i++){
            System.out.print(" "+al.get(i));
        }

        System.out.println(" ");

        for (Object object : al) {
            System.out.println(object);
        }

        
    }
}
