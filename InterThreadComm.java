public class InterThreadComm {
    int balence = 1000;

    public  synchronized void withdraw(int amount) {
        if(amount > balence){
            System.out.println("insufficient Balence , Kindly deposit the amount");
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            
        }
        balence -= amount;
        System.out.println("Remaining balence after withdrawl is : " + balence);
    }

    public synchronized void deposit(int amount) {
        balence += amount;
        System.out.println("balence after deposit : " + balence);
        notify();
    }

    public static void main(String[] args) throws InterruptedException {
        InterThreadComm aa = new InterThreadComm();
        Runnable r1 = new Runnable() {
            public void run() {
                for (int i = 1; i <= 5; i++) {
                    aa.withdraw(300);
                }
            }
        };

        Thread t1 = new Thread(r1);

        Runnable r2 = new Runnable() {
            public void run() {
                for (int i = 1; i <= 5; i++) {
                    aa.deposit(200);
                }
            }
        };

        Thread t2 = new Thread(r2);
        t1.start();
        t2.start();

        // when we use t1.join() after t1.start() ,  A deadlock occurs and program not execute

        t1.join();   // this only for execute sout in last   
        t2.join();
        System.out.println("Final balence: "+ aa.balence);
    
    }
}
