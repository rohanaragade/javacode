public class SleepThread extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException ee) {
                ee.printStackTrace();
            }
        }

    }

    public static void main(String[] args) {
        SleepThread t1 = new SleepThread();
        SleepThread t2 = new SleepThread();
        SleepThread t3 = new SleepThread();

        t1.start();
        t2.start();
        t3.start();
    }
}
