import java.util.Arrays;

public class Reader implements Runnable{
    private final ReadWriteData rw;
    private final int readerId;

    public Reader(ReadWriteData rw, int readerId) {
        this.rw = rw;
        this.readerId = readerId;
    }

    @Override
    public void run() {
        try{
            while(true){
                rw.startRead();
                System.out.println("Reader: "+readerId+" reads: "+rw.read());
                Thread.sleep(500);  //simulate the read time
                rw.endRead();
                Thread.sleep(500);  //time before reading again
            }
        }
        catch(InterruptedException e){
            System.out.println("Reader interrupted due to: "+ Arrays.toString(e.getStackTrace()));
            Thread.currentThread().interrupt();
        }
    }
}
