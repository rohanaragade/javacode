

public class AnotherOneWay{
    public static void main(String[] args) {
        Thread t1 = new Thread(){
            public void run(){
                System.out.println(Thread.currentThread().getName());
            }
        };
        t1.start();

        Thread t2 = new Thread(){
            public void run(){
                System.out.println(Thread.currentThread().getName());
            }
        };
        t2.start();

    }
} 


// class Sl extends Thread {
//     public void run()
//     {
//         System.out.println(Thread.currentThread().getName());
//     }
// }

// public class AnotherOneWay {
//     public static void main(String[] args) {
//         Sl s1 = new Sl();
//         Sl s2 = new Sl();
//         Sl s3 = new Sl();

//         s1.start();
//         s2.start();
//         s3.start();
//     }
// }