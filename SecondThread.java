// here only one work is there so one runnable instace is assiened to other threads.
//if we cretes another runnable instace and assiend to other threds ,same work is performed so that why we assiend one runnable instance to other threads.



public class SecondThread implements Runnable {
    public void run() {
        System.out.println(Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        Runnable r1 = new SecondThread();
        Thread t1 = new Thread(r1);

        // Runnable r2 = new SecondThread();
        Thread t2 = new Thread(r1);

        // Runnable r3 = new SecondThread();
        Thread t3 = new Thread(r1);

        t1.start();
        t2.start();
        t3.start();

    }
}
