package MultiThreading.Lock.Explicit;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {
    private int balance = 1000;

    private final Lock lock = new ReentrantLock();

    public int getBalance() {
        return balance;
    }

    public void withdraw(int amount) throws InterruptedException {
        System.out.println("Thread " + Thread.currentThread().getName() + " Withdrawing " + amount);

        if (lock.tryLock()) {// trying to acquire the lock
            // 4000,TimeUnit.MILLISECONDS
            // lock acquired

            try {
                Thread.sleep(5000);
                balance -= amount;
                System.out.println("Thread " + Thread.currentThread().getName() + " Successfully Withdrawn " + amount);
                System.out.println("Thread " + Thread.currentThread().getName() + " New Balance " + balance);

            } catch (Exception e) {
                // TODO: handle exception
                Thread.currentThread().interrupt();
            } finally {
                lock.unlock(); // releasing the lock
            }
        } else {
            // lock not acquired
            System.out.println("Thread " + Thread.currentThread().getName()
                    + " Unable to acquire lock, hence cannot withdraw, please try later");
        }

    }
}
