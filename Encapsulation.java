class A {
    private int a;

    public void setdata(int a) {
        this.a = a;
    }

    public int getdata() {
        return a;
    }

}

public class Encapsulation {
    public static void main(String[] args) {
        A aa = new A();
        aa.setdata(20);
        System.out.println(aa.getdata());
        // System.out.println(aa.a); CE

    }
}
