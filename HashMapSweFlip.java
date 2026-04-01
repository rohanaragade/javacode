import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

class FlipKart {
    int itemid;
    String itemname;

    FlipKart(int itemid, String itemname) {
        this.itemid = itemid;
        this.itemname = itemname;
    }
}

class Swiggy {
    int prodid;
    String prodname;

    Swiggy(int prodid, String prodname) {
        this.prodid = prodid;
        this.prodname = prodname;
    }
}

public class HashMapSweFlip {
    public static void main(String[] args) {
        HashMap<FlipKart, Swiggy> hp = new HashMap<FlipKart, Swiggy>();
        hp.put(new FlipKart(11, "Camera"), new Swiggy(111, "Pizza"));
        hp.put(new FlipKart(12, "Laptop"), new Swiggy(112, "Biryani"));
        hp.put(new FlipKart(13, "Insta30"), new Swiggy(113, "Momo"));

        Set ss = hp.entrySet();

        Iterator ii = ss.iterator();

        while (ii.hasNext()) {
            Map.Entry me = (Map.Entry) ii.next();
            FlipKart ff = (FlipKart) me.getKey();
            Swiggy sw = (Swiggy) me.getValue();
            System.out.print(ff.itemid + " " + ff.itemname + "<< >>") ;
            
            System.out.println(sw.prodid + " " + sw.prodname);

        }

    }
}
