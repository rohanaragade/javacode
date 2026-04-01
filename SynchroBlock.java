public class SynchroBlock {
    String ss = "Lock and key";

    public void showw() {
        System.out.println("good morning");
        System.out.println("breakfasrt");

        synchronized (ss) {
            System.out.println("Before");
            for (int i = 1; i <= 5; i++) {
                System.out.println(i);
            }
            System.out.println("After");
        }
        System.out.println("Good night");
        System.out.println("Belt");
    }

    public static void main(String[] args) {
        SynchroBlock s1 = new SynchroBlock();
        Runnable r1 = new Runnable() {
            public void run() {
                s1.showw();
            }
        };

        Thread t1 = new Thread(r1, "Rohan");
        Thread t2 = new Thread(r1, "Argade");
        Thread t3 = new Thread(r1, "Pune");

        t1.start();
        t2.start();
        t3.start();
    }
}
