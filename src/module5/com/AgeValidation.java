package module5.com;
public class AgeValidation {
    public static void main(String[] args) {
        try {
            int age = 16;

            if (age < 18) {
                throw new ArithmeticException("Age is less than 18.");
            } else {
                System.out.println("Valid age.");
            }

        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}