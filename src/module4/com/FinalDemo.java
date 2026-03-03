package module4.com;
final class FinalClass {
    final int number = 10;

    final void display() {
        System.out.println("Final method cannot be overridden.");
    }
}

public class FinalDemo {
    public static void main(String[] args) {
        FinalClass obj = new FinalClass();
        obj.display();
        System.out.println("Final Variable: " + obj.number);
    }
}