import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class SharedCounter {
    int counter = 1;
    final int MAX= 100;
    Lock lock = new ReentrantLock();
    Condition condition = lock.newCondition();
}
