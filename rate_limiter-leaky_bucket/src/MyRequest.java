public class MyRequest implements Runnable {
    private final int requestId;

    public MyRequest(int requestId) {
        this.requestId = requestId;
    }

    @Override
    public void run() {
        System.out.println("Processing request " + requestId +
                " by " + Thread.currentThread().getName());
    }
}
