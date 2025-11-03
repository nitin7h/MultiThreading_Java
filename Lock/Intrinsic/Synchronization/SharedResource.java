package MultiThreading.Lock.Intrinsic.Synchronization;

public class SharedResource {
    private int counter = 0;

    // Synchronized method to ensure thread-safe access, preventing race conditions
    //only one thread can execute this method at a time
    // this is intrinsic lock
    public synchronized void increment() {
        counter++;
    }

    public int getCounter() {
        return counter;
    }
}
