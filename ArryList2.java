import java.util.ArrayList;

public class ArryList2 {
    public static void main(String[] args) {
        ArrayList al = new ArrayList<>();
        al.add("cyber");
        al.add("Success");
        al.add("Pune");
        al.add("45");
        System.out.println(al);

        for(Object o : al){
            String ss = (String)o;
            System.out.println(ss);
        }


        // if 45 is taken as int then use instaceof for excepn

        // for(Object o : al){
        //     if(o instanceof String){
        //     String ss = (String)o;
        //     System.out.println(ss);}
        // }
    }
}
