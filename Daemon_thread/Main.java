package MultiThreading.Daemon_thread;

public class Main {

    public static void main(String[] args) {

        DaemonThread daemonThread = new DaemonThread("Daemon thread");
        // Setting the thread as a daemon thread
        daemonThread.setDaemon(true); // JVM will not wait for this thread to finish its execution

        // JVM will wait for user threads to finish its execution, after that it will terminate all daemon threads
        UserThread t1 = new UserThread("t1");
        UserThread t2 = new UserThread("t2");

        daemonThread.start();
        t1.start();
        t2.start();

        // Main thread execution which is user thread
        System.out.println("Main thread is running: " + Thread.currentThread().getName());

    }
}