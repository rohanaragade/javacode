class Deadlock1 {
    String s1 = "Shoes";
    String s2 = "jacket";

    public void zudio() {
        synchronized (s1) {
            System.out.println("Shoes from Zudio");
            synchronized (s2) {
                System.out.println("jacket from Zudio");
            }
        }
    }

    public void westside() {
        synchronized (s2) {
            System.out.println("jacket from Westside");
            synchronized (s1) {
                System.out.println("Shoes from Westside");
            }
        }
    }

}

class Deadlock {
    public static void main(String[] args) {
        Deadlock1 d1 = new Deadlock1();
        Runnable r1 = new Runnable() {
            public void run() {
                d1.zudio();
            }
        };
        Thread t1 = new Thread(r1, "zudio");
        
        Runnable r2 = new Runnable() {
            public void run() {
                d1.westside();
            }
        };
        Thread t2 = new Thread(r2, "westside");
        t1.start();
        t2.start();
    }
}
