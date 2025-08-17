import java.util.Arrays;

public class Writer implements Runnable{
    private final ReadWriteData rw;
    private final int writerId;
    private int dataVersion = 1;

    public Writer(ReadWriteData rw, int writerId) {
        this.rw = rw;
        this.writerId = writerId;
    }

    @Override
    public void run() {
        try{
            while (true){
                rw.startWrite();
                String newData = "Data --version: "+dataVersion+ " from Writer "+writerId;
                rw.write(newData);
                System.out.println("Writer: "+writerId+" writes: "+newData);
                dataVersion++;
                Thread.sleep(500);  // simulate write time
                rw.endWrite();
                Thread.sleep(1000);  // time before writing again
            }
        }
        catch(InterruptedException e){
            System.out.println("Writer interrupted due to: "+ Arrays.toString(e.getStackTrace()));
            Thread.currentThread().interrupt();
        }
    }
}
