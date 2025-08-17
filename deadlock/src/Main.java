import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

public class Main {
    public static void main(String[] args) {
        System.out.println("Deadlock implementation using Multithreading");
        Semaphore semaphore = new Semaphore(1);
        ReentrantLock mutex = new ReentrantLock();

        Thread t1 = new Thread(new Process1(semaphore,mutex));
        Thread t2 = new Thread(new Process2(semaphore,mutex));

        t1.start();
        t2.start();
    }
}