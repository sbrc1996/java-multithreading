import java.util.Arrays;

public class Consumer implements Runnable{
    private final SharedBuffer buffer;

    public Consumer(SharedBuffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        try {
            while(true){
                buffer.consume();
                Thread.sleep(200);     // simulate time taken to consume
            }
        }
        catch (InterruptedException e){
            System.out.println("Consumer has been interrupted. "+ Arrays.toString(e.getStackTrace()));
            Thread.currentThread().interrupt();
        }
    }
}
