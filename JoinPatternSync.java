public class JoinPatternSync {
    public static void main(String[] args) throws InterruptedException {
        Runnable r1 = new Runnable() {
            public void run() {
                for (int i = 1; i <= 5; i++) {
                    for (int j = 1; j <= i; j++) {
                        System.out.print("*");
                        try {
                            Thread.sleep(500);
                        } catch (InterruptedException ee) {
                            ee.printStackTrace();
                        }
                    }
                    System.out.println();
                }
            }
        };

        Thread t1 = new Thread(r1);

        Runnable r2 = new Runnable() {
            public void run() {
                for (int i = 5; i >= 1; i--) {
                    for (int j = 1; j <= i; j++) {
                        System.out.print("*");
                        try {
                            Thread.sleep(500);
                        } catch (InterruptedException ee) {
                            ee.printStackTrace();
                        }
                    }
                    System.out.println();
                }
            }
        };

        Thread t2 = new Thread(r2);

        Runnable r3 = new Runnable() {
            public void run() {
                for (int i = 1; i <= 5; i++) {
                    for (int j = 1; j <= 5; j++) {
                        System.out.print("*");
                        try {
                            Thread.sleep(500);
                        } catch (InterruptedException ee) {
                            ee.printStackTrace();
                        }
                    }
                    System.out.println();
                }
            }
        };

        Thread t3 = new Thread(r3);

        t1.start();
        t1.join();
        t2.start();
        t2.join();
        t3.start();

    }
}
