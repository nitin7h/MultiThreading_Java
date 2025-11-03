package MultiThreading.thread_creation.class_Thread;

public class JavaThread extends Thread{
    @Override
    public void run() {
        System.out.println("New Thread is running...");
        System.out.println("New Thread Name: " + Thread.currentThread().getName());
        
    }

    public static void main(String[] args) {
       

        // Creating and starting a new thread
        JavaThread t1 = new JavaThread();
        t1.start(); // Start the thread, which calls the run() method


          // Main thread execution, bydefoult java creates a main thread
        System.out.println("Main Thread Started");
        System.out.println("Main Thread Name: " + Thread.currentThread().getName());


        // main and t1 are running concurrently or in parallel
       
       
    }
}
