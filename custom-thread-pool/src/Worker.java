import java.util.concurrent.BlockingQueue;

/**
* Workers are meant to be permanent threads that keep running,
* so extending Thread is simpler and more intuitive.
* In most best practices → “Prefer Runnable over Thread” (because Runnable allows composition and reusability).
* But in this particular case, since the worker is the thread itself, extending Thread is a clean choice.*/
public class Worker extends Thread{
    private final BlockingQueue<Runnable> taskQueue;
    private final CustomThreadPool pool;

    public Worker(String name, BlockingQueue<Runnable> taskQueue, CustomThreadPool pool) {
        super(name);
        this.taskQueue = taskQueue;
        this.pool = pool;
    }

    @Override
    public void run() {
        while(!pool.isShutdown() || !taskQueue.isEmpty()){
            try{
                Runnable task = taskQueue.take();
                pool.markBusy(this);        //mark this thread as busy
                try {
                    task.run();
                }finally {
                    pool.markIdle(this);    //mark this thread as idle
                }
            }
            catch (InterruptedException e){
                if(pool.isShutdown())
                    break;      // exit if shutdown
            }
        }
    }
}
