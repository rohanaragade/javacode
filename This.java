public class This {
    int b = 20;

    void m1() {
        System.out.println(b);
        System.out.println(this.b);
    }

    public static void main(String[] args) {
        This aa = new This();
        aa.m1();
        System.out.println(aa.b);
    }
}

// this keyword is special type of keyword that reffers/stores the cureent class object address.

// this keyword is used when local var is same as instace var 