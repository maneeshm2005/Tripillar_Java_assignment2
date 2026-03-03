package module5.com;
import java.io.FileReader;

public class ExceptionTypes {
    public static void main(String[] args) {

        try {
            int a = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Unchecked Exception: " + e);
        }

        // Checked Exception
        try {
            FileReader file = new FileReader("test.txt");
        } catch (Exception e) {
            System.out.println("Checked Exception: " + e);
        }
    }
}