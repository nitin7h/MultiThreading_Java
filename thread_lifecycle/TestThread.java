package MultiThreading.thread_lifecycle;

public class TestThread  extends Thread {
    @Override
    public void run() {
         // Thread is in running state
        System.out.println("RUNNING STATE");

        try {
            Thread.sleep(5000); // Sleep for 5 seconds to simulate work
          
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
    
}
