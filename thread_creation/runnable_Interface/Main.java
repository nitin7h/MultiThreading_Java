package MultiThreading.thread_creation.runnable_Interface;

public class Main {

    public static void main(String[] args) {
        // Main thread execution, bydefoult java creates a main thread
        System.out.println("Main Thread Started");
        System.out.println("Main Thread Name: " + Thread.currentThread().getName());

        Test test = new Test(); // Create a Runnable object

        Thread t1 = new Thread(test); // Creating and starting a new thread using the Runnable object
        t1.start(); // Start the thread, which calls the run() method of the Runnable

    }
}
