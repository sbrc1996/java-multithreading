import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Printing the sequence ABC ABC ABC ..... using multithreading");

        Printer printer = new Printer(5);
        Thread threadA = new Thread(new PrintA(printer));
        Thread threadB = new Thread(new PrintB(printer));
        Thread threadC = new Thread(new PrintC(printer));

        threadA.start();
        threadB.start();
        threadC.start();

        try{
            threadA.join();
            threadB.join();
            threadC.join();
        }
        catch (InterruptedException e){
            System.out.println(Arrays.toString(e.getStackTrace()));
        }

        System.out.println();
        System.out.println("The Sequence has been printed successfully!!");
    }
}