import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

public class Process1 implements Runnable{
    private final Semaphore semaphore;
    private final ReentrantLock mutex;

    public Process1(Semaphore semaphore, ReentrantLock mutex) {
        this.semaphore = semaphore;
        this.mutex = mutex;
    }

    @Override
    public void run() {
        try{
            semaphore.acquire();    // Acquire Semaphore first
            System.out.println("Process 1 acquired the semaphore");
            Thread.sleep(1000);
            System.out.println("Process 1 waiting for mutex");
            mutex.lock();          //uses the mutex to enter Critical section

            System.out.println("Process 1 is now in critical section");

            //Release both
            mutex.unlock();
            semaphore.release();
            System.out.println("Process 1 completed");
        }
        catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}
