public class Printer {
    private int state = 0;      //0->A, 1->B, 2->C
    private int MAX_COUNT;      //# of times ABC is printed

    public Printer(int MAX_COUNT) {
        this.MAX_COUNT = MAX_COUNT;
    }

    public synchronized void printA(){
        for(int i=0;i<MAX_COUNT;i++){
            while(state != 0){
                try{
                    //Not thread A's turn
                    wait();
                }
                catch (InterruptedException e){
                    Thread.currentThread().interrupt();
                }
            }
            System.out.print("A");
            state = 1;
            notifyAll();
        }
    }

    public synchronized void printB(){
        for(int i=0;i<MAX_COUNT;i++){
            while(state != 1){
                try{
                    //Not thread B's turn
                    wait();
                }
                catch (InterruptedException e){
                    Thread.currentThread().interrupt();
                }
            }
            System.out.print("B");
            state = 2;
            notifyAll();
        }
    }

    public synchronized void printC(){
        for(int i=0;i<MAX_COUNT;i++){
            while(state != 2){
                try{
                    //Not thread C's turn
                    wait();
                }
                catch (InterruptedException e){
                    Thread.currentThread().interrupt();
                }
            }
            System.out.print("C ");
            state = 0;
            notifyAll();
        }
    }
}
