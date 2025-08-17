public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Implementation of Rate Limited using Leaky Bucket");

        // bucket with capacity 20, leaks 1 request every 1000ms (1 sec)
        LeakyBucket leakyBucket = new LeakyBucket(30,500);

        //Create 50 user threads mimicking the HTTP requests
        for(int i=0;i<50;i++){
            try {
                leakyBucket.allowRequest(new MyRequest(i));
            } catch (TooManyRequestException e) {
                System.out.println("Request " + i + " rejected: " + e.getMessage());
            }
            Thread.sleep(100);
        }

    }
}