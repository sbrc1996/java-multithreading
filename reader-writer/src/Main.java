public class Main {
    public static void main(String[] args) {
        System.out.println("Reader Writer example using multithreading");
        ReadWriteData sharedData = new ReadWriteData();

        //Start the readers
        for(int i=0;i<4;i++){
            new Thread(new Reader(sharedData,i)).start();
        }
        //Start the writers
        for(int i=0;i<2;i++){
            new Thread(new Writer(sharedData,i)).start();
        }
    }
}