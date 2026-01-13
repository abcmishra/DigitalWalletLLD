import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LockManager {
    private final ConcurrentHashMap<String, ReentrantLock> locks =  new ConcurrentHashMap<>();
    public Lock acquire(String resourceId){
        locks.putIfAbsent(resourceId,new ReentrantLock());
        Lock lock = locks.get(resourceId);
        lock.lock();
        return lock;
    }
}
