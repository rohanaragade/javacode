public class JoinThread extends Thread {
    public void run() {
        System.out.println("Before Sleeping");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
            try {
                Thread.sleep(200);
            } catch (InterruptedException ee) {
                ee.printStackTrace();
            }
        }
        System.out.println("After Sleeping");

    }

    public static void main(String[] args) throws InterruptedException {
        JoinThread t1 = new JoinThread();
        JoinThread t2 = new JoinThread();
        JoinThread t3 = new JoinThread();

        t1.start();
        t1.join();
        // t1.join(2000); then its not in sync, t2 wait only for 2 sec, if t1 not complete under 2 sec then t2 will be start   
        t2.start();
        t2.join();
        t3.start();
        System.out.println("hii");
    }
}
