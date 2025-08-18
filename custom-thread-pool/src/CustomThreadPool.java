import java.util.Map;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

public class CustomThreadPool {
    private int poolSize;
    private final BlockingQueue<Runnable> taskQueue;  //to store the user tasks
    private final Worker[] workerThreads;
    private volatile boolean isShutdown = false;
    //Hashmap to track which threads are idle or busy
    private final Map<Worker,Boolean> workerThreadStatus = new ConcurrentHashMap<>();

    public CustomThreadPool(int poolSize) {
        this.poolSize = poolSize;
        taskQueue = new LinkedBlockingQueue<>(10);
        workerThreads = new Worker[poolSize];

        //Start the pre-defined worker threads
        for(int i=0;i<poolSize;i++){
            workerThreads[i] = new Worker("Worker-"+i,taskQueue,this);
            markIdle(workerThreads[i]);
            workerThreads[i].start();
        }

        //Start co-ordinator thread
        new Thread(this::batchCoordinator, "Batch-Coordinator").start();
    }

    //===Co-coordinator Logic
    private void batchCoordinator() {
        while(!isShutdown || !taskQueue.isEmpty()){
            try{
                int batchSize = Math.min(poolSize,taskQueue.size());
                if(batchSize == 0){
                    Thread.sleep(2000);
                    continue;
                }
                System.out.println("Starting new batch of size " + batchSize);

                //Wait for 2 seconds until this batch finishes
                Thread.sleep(2000);
            }
            catch (InterruptedException e){
                if(isShutdown)
                    break;
            }
        }
    }


    /**
    Submit method to upload the user defined Runnable threads into the Blocking queue
    * */
    public void submit(Runnable userTask) throws InterruptedException {
        if(!isShutdown){
            taskQueue.put(userTask);
        }
    }
    /**
    * Shutdown method to gracefully shutdown the entire thread pool
    * */
    public void shutdown(){
        isShutdown = true;
        for(Thread worker:workerThreads)
            worker.interrupt();     //wake up the sleeping worker threads and stop them
    }

    public boolean isShutdown() {
        return isShutdown;
    }
    public int getPoolSize(){return poolSize;}

    //---busy/idle tracking
    protected void markBusy(Worker worker){
        workerThreadStatus.put(worker,true);        //current thread is busy
    }
    protected void markIdle(Worker worker){
        workerThreadStatus.put(worker,false);       //current thread is idle
    }

    public int getBusyCount(){
        int count = 0;
        for(Boolean b : workerThreadStatus.values()){
            if(b == true)
                count++;
        }
        return count;
    }

    public int getIdleCount(){
        int count = 0;
        for(Boolean b : workerThreadStatus.values()){
            if(b == false)
                count++;
        }
        return count;
    }

    public Map<Worker,Boolean> getWorkerThreadStatus(){
        return workerThreadStatus;
    }
}
