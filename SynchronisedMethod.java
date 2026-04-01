
// Instace Synchronised Method =>

// public class SynchronisedMethod {
//     public synchronized void display() {            // shared resorce
//         System.out.println("Before");
//         System.out.println(Thread.currentThread().getName());
//         for (int i = 1; i <= 5; i++) {
//             System.out.println(i);
//         }
//         System.out.println("After");
//     }

//     public static void main(String[] args) {
//         SynchronisedMethod s1 = new SynchronisedMethod();
//         Runnable r1 = new Runnable() {
//             public void run(){
//                 s1.display();
//             }
//         };

//         Thread t1 = new Thread(r1,"Rohan");
//         Thread t2 = new Thread(r1,"Aragade");
//         Thread t3 = new Thread(r1,"Pune");

//         t1.start();
//         t2.start();
//         t3.start();

//     }
// }

// static synchronised Method =>

public class SynchronisedMethod {
    public synchronized static void display() { // shared resorce
        System.out.println("Before");
        System.out.println(Thread.currentThread().getName());
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
        System.out.println("After");
    }

    public static void main(String[] args) {
        Runnable r1 = new Runnable() {
            public void run() {
                display();
            }
        };

        Thread t1 = new Thread(r1, "Rohan");
        Thread t2 = new Thread(r1, "Aragade");
        Thread t3 = new Thread(r1, "Pune");

        t1.start();
        t2.start();
        t3.start();

    }
}
