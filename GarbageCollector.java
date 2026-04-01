// finalize() = > its  callaed by garbage collector to clens the memory or unused objects 


public class GarbageCollector {
    public void finalize() {    
        System.out.println("Clens the Memory");
        System.out.println(Thread.currentThread().isDaemon());
    }

    public static void main(String[] args) {
        GarbageCollector g1 = new GarbageCollector();
        g1 = null;

        GarbageCollector g2 = new GarbageCollector();
        g2 = null;

        GarbageCollector g3 = new GarbageCollector();
        System.out.println(g3.hashCode());

        System.gc();  // calls the finalize()

    }
}
