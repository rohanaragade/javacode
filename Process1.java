import java.io.IOException;

public class Process1 {
    public static void main(String[] args) {
        try {
            Process p1 = new ProcessBuilder("Notepad.exe").start();
            Process p2 = new ProcessBuilder("calc.exe").start();
        } catch (IOException ee) {
            ee.printStackTrace();
        }
    }
}
