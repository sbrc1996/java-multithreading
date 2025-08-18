public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Custom Thread Pool using Blocking Queue and Multithreading");

        CustomThreadPool pool = new CustomThreadPool(3);

        // Start monitor thread (refresh every 1 sec)
        PoolMonitor monitor = new PoolMonitor(pool, 1000);
        monitor.start();

        //Create the user tasks each of type runnable
        for(int i=1;i<=12;i++){
            int taskId = i;
            pool.submit(new MyThread(taskId));      //push these user tasks to the blocking queue
        }



        Thread.sleep(3000); // wait for 3 seconds for tasks to complete
        pool.shutdown();
    }
}