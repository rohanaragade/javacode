// Thread priority is just a suggestion to the OS /THREAD scheduler which thread gets more cpu time

// Not guaranteed - high priority threads may still run after low priority ones


public class ThreadPrior extends Thread {
    public void run(){
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getPriority());
    }
    public static void main(String[] args) {
        ThreadPrior t1 = new ThreadPrior();
        t1.setName("Rohan");
        t1.setPriority(9);

        ThreadPrior t2 = new ThreadPrior();
        t2.setName("Aragade");
        t2.setPriority(1);
       

        ThreadPrior t3 = new ThreadPrior();
        t3.setName("Pune");

        t1.start();
        t2.start();
        t3.start();

        
    }
}
