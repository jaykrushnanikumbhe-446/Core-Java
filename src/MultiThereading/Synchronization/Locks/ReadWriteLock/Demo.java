package MultiThereading.Synchronization.Locks.ReadWriteLock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Demo {
    public static void main(String[] args) {
        SharedResource_2 sr = new SharedResource_2();

        Thread r1 = new Thread(() -> sr.read(),"Thread 1");
        Thread r2 = new Thread(() -> sr.read(),"Thread 2");
        Thread r3 = new Thread(() -> sr.read(),"Thread 3");

        Thread w1 = new Thread(() -> sr.write(10),"Thread 4");
        Thread w2 = new Thread(() -> sr.write(20),"Thread 5");
        Thread w3 = new Thread(() -> sr.write(30),"Thread 6");

        r1.start();
        r2.start();
        r3.start();
        w1.start();
        w2.start();
        w3.start();

    }
}

class SharedResource_2 {
    private int value = 0;

    ReadWriteLock rwLock = new ReentrantReadWriteLock();
    Lock rl = rwLock.readLock(); // shared 
    Lock wl = rwLock.writeLock(); // exclusive

    public int read() {
        rl.lock();
        try {
            try {
                Thread.sleep(1000);
            }
            catch(Exception e) {}
            System.out.println(Thread.currentThread().getName() + " reads value as " + value);
            return value;
        }
        finally {
            rl.unlock();
        }
    }
    public void write(int newValue) {
        wl.lock();
        try {
            try {
                Thread.sleep(1000);
            }
            catch(Exception e) {}
            value = newValue;
            System.out.println(Thread.currentThread().getName() + " changes value to " + value);
        }
        finally {
            wl.unlock();
        }
    }
}