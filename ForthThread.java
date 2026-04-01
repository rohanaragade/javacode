// here each thread has different work that is multitasking
// each thread has differnt run method for differnt purpose

// Anonymous Classes in Java are local classes without a name that are declared and instantiated in a single expression. They're used to quickly implement interfaces or extend classes without creating a separate named class.


// 1. Anonymous Class Implementing an Interface
// java
// 2. Anonymous Class Extending a Class


public class ForthThread {
    public static void main(String[] args) {
        Runnable r1 = new Runnable() {
            public void run(){
                System.out.println("Advance Java ");
            }
        };

        Thread t1 = new Thread(r1);

        Runnable r2 = new Runnable() {
            public void run(){
                System.out.println("Starts Today");
            }
        };

        Thread t2 = new Thread(r2);


        Runnable r3 = new Runnable() {
            public void run(){
                System.out.println("Airline");
            }
        };

        Thread t3 = new Thread(r3);

        t1.start();
        t2.start();
        t3.start();

    }
}
