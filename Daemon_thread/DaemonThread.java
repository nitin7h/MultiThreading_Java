package MultiThreading.Daemon_thread;

public class DaemonThread extends Thread {

    public DaemonThread(String name) {
        super(name);
    }

    @Override
    public void run() {
      while (true) {
         System.out.println("Daemon thread is running: " + Thread.currentThread().getName() );
      }
    }

    
}
