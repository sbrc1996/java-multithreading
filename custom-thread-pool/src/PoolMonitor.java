/**
* This thread is used to print the status of the Custom Thread Pool every few milliseconds
* */
public class PoolMonitor extends Thread{
    private final CustomThreadPool pool;
    private final long interval;

    public PoolMonitor(CustomThreadPool pool, long interval) {
        super("Pool-monitor thread");
        this.pool = pool;
        this.interval = interval;
        this.setDaemon(true);           // so it doesn’t block JVM shutdown
    }

    @Override
    public void run() {
        try{
            System.out.println("=== Thread Pool Status ===");
            System.out.println("Busy: " + pool.getBusyCount() + ", Idle: " + pool.getIdleCount());
            pool.getWorkerThreadStatus().forEach((worker, status) ->
                    System.out.println(worker.getName() + " -> " + (status ? "Busy" : "Idle")));
            System.out.println("==========================\n");
            Thread.sleep(interval);
        }
        catch (InterruptedException e){
            Thread.currentThread().setDaemon(false);
            Thread.currentThread().interrupt();
        }
    }
}
