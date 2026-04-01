import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class MultipleExcepn {
    static void m1() throws FileNotFoundException, IOException {
        System.out.println("freedom");
        FileInputStream fis = new FileInputStream("D:\\Java\\Java.txt");
        fis.read();
    }

    public static void main(String[] args) throws FileNotFoundException, IOException {
        System.out.println("hii");
        m1();
        System.out.println("exit");
    }
}
