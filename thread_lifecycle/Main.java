package MultiThreading.thread_lifecycle;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        // Lifecycle of a thread

        TestThread t1 = new TestThread(); // New state
        System.out.println("Thread state after creation: " + t1.getState());

        t1.start(); // Runnable state
        System.out.println("Thread state after calling start(): " + t1.getState());

        // Adding a small sleep to ensure the thread has time to start
        Thread.sleep(100); // main thread Sleep for 100 milliseconds
        System.out.println("Thread state after sleep: " + t1.getState()); // Should be RUNNABLE or TIMED_WAITING

        t1.join(); // Waiting for the thread to finish
        System.out.println("Thread state after completion: " + t1.getState()); // TERMINATED (this line execute only after t1 is finished its task)

    }
}
