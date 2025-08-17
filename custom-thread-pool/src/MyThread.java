import java.util.Arrays;

public class MyThread implements Runnable{
    private int taskId;

    public MyThread(int taskId) {
        this.taskId = taskId;
    }

    @Override
    public void run() {
        System.out.println("Task "+taskId+" is running by "+Thread.currentThread().getName());
        try{
            Thread.sleep(500);  //simulate some work done
        }
        catch (InterruptedException e){
            System.out.println(Arrays.toString(e.getStackTrace()));
        }
    }
}
