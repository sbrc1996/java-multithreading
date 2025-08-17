public class ReadWriteData {
    private String data = "Initial Data";
    private boolean writing = false;    // is someone writing?
    private int readers = 0;    // count of active readers

    //Readers entry
    /*When a readers enters the critical section, then it increments the count
    * of the readers variable and also checks if a writers is already writing or not?*/
    public synchronized void startRead() throws InterruptedException {
        while(writing){
            wait();     //wait until the writer finishes writing..
        }
        readers++;
    }
    //Readers exit
    public synchronized void endRead(){
        readers--;
        if(readers == 0)
            notifyAll();        //wake up the waiting writers..
    }

    //Writer Entry
    /*If anyone is writing or reading already, we have to wait until they are finished*/
    public synchronized void startWrite() throws InterruptedException {
        if(writing || readers>0){
            wait();
        }
        writing = true;
    }

    //Writer Exit
    public synchronized void endWrite(){
        writing = false;
        notifyAll();
    }

    //Read method
    public String read(){
        return data;
    }

    //Write Method
    public void write(String message){
        this.data = message;
    }
}
