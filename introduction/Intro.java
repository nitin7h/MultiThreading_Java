package MultiThreading.introduction;

public class Intro {

    public static void main(String[] args) {
        // Main thread execution, bydefoult java creates a main thread
        System.out.println("Main Thread Started");
        System.out.println("Thread Name: " + Thread.currentThread().getName());
        System.out.println("Thread ID: " + Thread.currentThread().getId());
        System.out.println("Thread Priority: " + Thread.currentThread().getPriority());
    }
}