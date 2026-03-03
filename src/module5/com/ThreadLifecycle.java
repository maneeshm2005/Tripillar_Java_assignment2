package module5.com;
class LifeCycleThread extends Thread {
    public void run() {
        System.out.println("Thread is running...");
    }
}

public class ThreadLifecycle {
    public static void main(String[] args) {
        LifeCycleThread t = new LifeCycleThread();

        System.out.println("State after creation: " + t.getState());

        t.start();

        System.out.println("State after start: " + t.getState());
    }
}