import java.util.LinkedList;
import java.util.Queue;

public class SharedBuffer {
    private final Queue<Integer> queue = new LinkedList<>();
    private final int CAPACITY = 10;

    //Produce Method
    public synchronized void produce(int value) throws InterruptedException {
        if(queue.size() == CAPACITY){
            //the shared buffer is full we cannot add anymore items wait for consumer
            System.out.println("Buffer Full. Producer waiting....");
            wait();
        }

        queue.offer(value);
        System.out.println("Produced: "+value);
        notifyAll();    //notify the consumer threads that are waiting..
    }

    //Consume Method
    public synchronized int consume() throws InterruptedException {
        if(queue.isEmpty()){
            //the shared buffer is empty, we cannot consume wait for producer
            System.out.println("Buffer Empty. Consumer waiting...");
            wait();
        }

        int data = queue.poll();
        System.out.println("Consumed: "+data);
        notifyAll();    // notify the producers waiting to add data
        return data;
    }
}
