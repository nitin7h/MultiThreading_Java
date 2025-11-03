package MultiThreading.Daemon_thread;

public class UserThread extends Thread {

    public UserThread(String name) {
        super(name);
    }

    @Override
    public void run() {
      for (int i = 0; i < 5; i++) {
         System.out.println("User thread is running: " + Thread.currentThread().getName() );
      }
    }
    
}
