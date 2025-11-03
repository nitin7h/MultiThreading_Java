package MultiThreading.Lock.Explicit;

public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        Runnable task = new Runnable() { // Annonymous Inner Class
            @Override
            public void run() {
                try {
                    account.withdraw(500);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
        };

        Thread t1 = new Thread(task, "T1");
        Thread t2 = new Thread(task, "T2");

        t1.start();
        t2.start();

      
    }
}
