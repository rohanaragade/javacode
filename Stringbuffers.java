
public class Stringbuffers {   
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Rohan");
        System.out.println(sb);

        // StringBuffer sbi ="Rohan";
        // System.out.println(sb);   CE
    }
}

// StringBuffer is a class in Java used to create mutable strings.

// Unlike String (which is immutable, cannot be changed), StringBuffer allows you to modify the contents without creating a new object each time.

// Mutable: You can change (append, insert, delete) characters inside it.

// Thread-Safe: Methods of StringBuffer are synchronized (safe for multi-threading).

// Belongs to java.lang package (no need to import separately).