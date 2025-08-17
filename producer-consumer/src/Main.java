public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Producer Consumer Demo using multithreading.");
        SharedBuffer buffer = new SharedBuffer();

        Thread producerThread = new Thread(new Producer(buffer));
        Thread consumerThread = new Thread(new Consumer(buffer));

        producerThread.start();
        consumerThread.start();

    }
}