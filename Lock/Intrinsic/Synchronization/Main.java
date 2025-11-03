package MultiThreading.Lock.Intrinsic.Synchronization;

public class Main {
    public static void main(String[] args) {
        SharedResource sharedResource = new SharedResource();

        // Create multiple threads that increment the shared resource
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                sharedResource.increment();
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                sharedResource.increment();
            }
        });

        // Start the threads
        thread1.start();
        thread2.start();

        // Wait for both threads to finish
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Print the final value of the counter
        System.out.println("Final Counter Value: " + sharedResource.getCounter()); //axpected: 2000, but without synchronization, it may be less due to race conditions
    }
}
