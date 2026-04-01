public class LambdaRunnable {
    public static void main(String[] args) {
        Runnable r1 = new Runnable() {
            public void run() {
                System.out.println("Runnable Only");
            }
        };

        Thread t1 = new Thread(r1);
       
        Runnable r2 = () -> {
            System.out.println("lambda Runnable");
        };

        Thread t2 = new Thread(r2);
        t1.start();
        t2.start();
    }
}
