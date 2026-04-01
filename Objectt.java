
public class Objectt {
    public static void main(String[] args) {
        Object[] o = new Object[3];
        o[0] = new String("rohan");
        o[1] = new Integer(100);
        o[2] = new Character('x');

        for(Object oo : o){
            if(oo instanceof Integer){
                System.out.println(oo);
            }else if(oo instanceof String){
                System.out.println(oo);
            }if(oo instanceof Character){
                System.out.println(oo);
            }
      
        }

    }
}
