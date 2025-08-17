public class EvenPrinter implements Runnable{
    private final SharedCounter shared;

    public EvenPrinter(SharedCounter shared) {
        this.shared = shared;
    }

    @Override
    public void run() {
        while (true){
            shared.lock.lock();
            try{
                while(shared.counter%2 == 1){
                    if(shared.counter > shared.MAX){        //to prevent the end-of-loop deadlock condition
                        shared.condition.signalAll();       //wake up the remaining threads and exit
                        return;
                    }
                    shared.condition.await();
                }   //Wait for it's turn

                /*Here we are checking if the printing is done then till 100, then wake up all
                * the threads in the waiting area and exit from the loop*/
                if(shared.counter > shared.MAX){
                    shared.condition.signalAll();
                    break;
                }
                System.out.println(Thread.currentThread().getName() + " -> " + shared.counter++);
                shared.condition.signalAll();       // Wake up odd printer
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
