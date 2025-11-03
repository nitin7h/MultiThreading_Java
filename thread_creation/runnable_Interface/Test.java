package MultiThreading.thread_creation.runnable_Interface;

public class Test implements Runnable {
    @Override
    public void run() {
        System.out.println("New Thread is running...");
        System.out.println("New Thread Name: " + Thread.currentThread().getName());

    }
    
}
