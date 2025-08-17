import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

public class Process2 implements Runnable{
    private final Semaphore semaphore;
    private final ReentrantLock mutex;

    public Process2(Semaphore semaphore, ReentrantLock mutex) {
        this.semaphore = semaphore;
        this.mutex = mutex;
    }

    @Override
    public void run() {
        try{
            mutex.lock();
            System.out.println("Process2 acquired Mutex");
            Thread.sleep(100); // give time for Process1 to acquire Semaphore
            System.out.println("Process2 waiting for Semaphore...");
            semaphore.acquire(); // waits for Semaphore
            System.out.println("Process2 is in Critical Section");

            // Release both
            semaphore.release();
            mutex.unlock();
            System.out.println("Process 2 completed");
        }
        catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}
