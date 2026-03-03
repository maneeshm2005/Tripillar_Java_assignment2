package module4.com;
class GarbageDemo {
    @Override
    protected void finalize() {
        System.out.println("Garbage collected!");
    }

    public static void main(String[] args) {
        GarbageDemo obj1 = new GarbageDemo();
        GarbageDemo obj2 = new GarbageDemo();

        obj1 = null;
        obj2 = null;

        System.gc();
    }
}