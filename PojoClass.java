public class PojoClass {
    private int id;
    private String name;
    private  String tagline;
    private int price;

    PojoClass(){
        
    }

    PojoClass(int id,String name,String tagline,int price){
        this.id = id;
        this.name = name;
        this.tagline = tagline;
        this.price = price;
    }

    public void setId(int id){
        this.id = id;
    }
     public void setName(String name){
        this.name = name;
    }
     public void setTagline(String tagline){
        this.tagline = tagline;
    }
     public void setPrice(int price){
        this.price = price;
    }

    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getTagline(){
        return tagline;
    }
    public int getPrice(){
        return price;
    }

    public String toString(){
        return "Product [id="+id+" name="+name+" tagline="+tagline+" price="+price+"]";
    }

    public static void main(String[] args) {
        PojoClass p1 = new PojoClass(7,"Iphone","Security is Key",50000);

        PojoClass p2 = new PojoClass();
        p2.setId(3);
        p2.setName("Puma");
        p2.setTagline("Comfort");
        p2.setPrice(3000);

        System.out.println(p1);

        System.out.println("Product [id="+p2.getId()+" name="+p2.getName()+" tagline="+
        p2.getTagline()+" price="+p2.price+"]");  


         PojoClass p3 = new PojoClass(18,"Rolex","Identity",1500000);
        
         System.out.println(p3);
    }


}
