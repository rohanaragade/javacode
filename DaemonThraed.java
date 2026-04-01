// a daemom thread is low prirority thread that runs in background to perform the tasks such as garbage collection and provide services to user thread.
// A life of daemomn thread depends on the mercy of user thraeeds , meaning the when the all user thread finish its excecution , the jvm automatically terminates the ddaemon thread.
// basic ex of daemon thread are garabage collector = clean the memory , finalizer = non used obeject destroy in gc,event dispatcher = java swing(Gui craete).

// clean the unused objects.


public class DaemonThraed extends Thread {
    public void run(){
        if(Thread.currentThread().isDaemon()){
            // try{
            // Thread.sleep(2000);
            // }
            // catch(InterruptedException e){
            //     e.printStackTrace();
            // }
            System.out.println("Daemon Thraed");
        }else{
            System.out.println("User Thraed");
        }
    }
    public static void main(String[] args) {
        DaemonThraed t1 = new DaemonThraed();
        DaemonThraed t2 = new DaemonThraed();  // t1 t2 t3 user thread
        DaemonThraed t3 = new DaemonThraed();
        
        t1.start();
        t2.start();
        t3.start();

        DaemonThraed d1 = new DaemonThraed();   // d1 is daemon thread
        d1.setDaemon(true);
        d1.start();
    }
}
