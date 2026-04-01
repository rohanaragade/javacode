import java.util.ArrayList;

class Emp{
    int eid;
    String ename;
    Emp(int eid,String ename){
        this.eid = eid;
        this.ename = ename;

    }
}

public class InstanceOF {
    public static void main(String[] args) {
        ArrayList nl = new ArrayList();
        nl.add(100);
        nl.add("Rohan");
        nl.add(new Emp(7, "Argade"));

        for(Object o : nl){
            if(o instanceof Integer){
                Integer i = (Integer)o;
                System.out.println(i);
            }else if(o instanceof String){
                String s = (String)o;
                System.out.println(s);
            }else if(o instanceof Emp){
                Emp e = (Emp)o;
                System.out.println(e.eid+" - "+e.ename);
            }
            
        }

    }
}
