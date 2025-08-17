import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class LeakyBucket {
    private final BlockingQueue<Runnable> bucket;
    private final int capacity;
    private final long leakIntervalMillis;

    public LeakyBucket(int capacity, long leakIntervalMillis) {
        this.bucket = new ArrayBlockingQueue<>(capacity);
        this.capacity = capacity;
        this.leakIntervalMillis = leakIntervalMillis;
        startLeaking();
    }

    //add request to the bucket
    public void allowRequest(Runnable task){
        if(!bucket.offer(task)){    //if offer returns false then queue is full drop the task
            throw new TooManyRequestException("429 Too many requests");
        }
    }

    //Background leaker thread..
    private void startLeaking() {
        Thread leaker = new Thread(new Runnable() {
            @Override
            public void run() {
                while(true){
                    try{
                        Runnable task = bucket.take();  // block until a request is available
                        task.run();                     // process the request
                        Thread.sleep(leakIntervalMillis);   // leak at fixed interval
                    }
                    catch (InterruptedException e){
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }
        });
        leaker.setDaemon(true);
        leaker.start();
    }
}
