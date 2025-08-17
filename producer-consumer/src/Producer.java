import java.util.Arrays;

public class Producer implements Runnable{
    private final SharedBuffer buffer;

    public Producer(SharedBuffer sharedBuffer) {
        this.buffer = sharedBuffer;
    }

    @Override
    public void run() {
        int value = 0;
        try {
            while(true){
                buffer.produce(value++);
                Thread.sleep(1000);     // simulate time taken to produce
            }
        }
        catch (InterruptedException  e){
            System.out.println("Producer has been interrupted. "+ Arrays.toString(e.getStackTrace()));
            Thread.currentThread().interrupt();
        }

    }
}
