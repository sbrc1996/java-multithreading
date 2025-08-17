public class OddPrinter implements Runnable{
    private final SharedCounter shared;

    public OddPrinter(SharedCounter shared) {
        this.shared = shared;
    }

    @Override
    public void run() {
        while (true){
            shared.lock.lock();         //acquire the lock
            try{
                while(shared.counter%2 == 0){
                    if(shared.counter > shared.MAX){        //to prevent the end-of-loop deadlock condition
                        shared.condition.signalAll();       //wake up the remaining threads and exit
                        return;
                    }
                    shared.condition.await();
                }   //Wait for it's turn
                /**/
                if(shared.counter > shared.MAX){
                    shared.condition.signalAll();
                    break;
                }
                System.out.println(Thread.currentThread().getName() + " -> " + shared.counter++);
                shared.condition.signalAll();       // Wake up even printer
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
                break;
            }
            finally {
                shared.lock.unlock();   //release the lock
            }
        }
    }
}
