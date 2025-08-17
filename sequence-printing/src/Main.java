
public class Main {
    public static void main(String[] args) {
        System.out.println("Printing the sequence from 1 to 100 using 2 threads and lock");
        SharedCounter sharedCounter = new SharedCounter();

        Thread oddThread = new Thread(new OddPrinter(sharedCounter),"Odd-Thread");
        Thread evenThread = new Thread(new EvenPrinter(sharedCounter),"Even-Thread");

        oddThread.start();
        evenThread.start();

        try{
            oddThread.join();
            evenThread.join();
        }
        catch (InterruptedException e){
            e.printStackTrace();
        }

        System.out.println("Finished Printing from 1 to 100");
    }
}