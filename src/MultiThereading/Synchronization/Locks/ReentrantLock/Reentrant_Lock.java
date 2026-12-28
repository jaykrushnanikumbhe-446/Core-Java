package MultiThereading.Synchronization.Locks.ReentrantLock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class Count_1 {
    Lock lock = new ReentrantLock();
    void f1(){
        lock.lock();
        try{
            System.out.println(Thread.currentThread().getName()+ " Entered ∆");
            try{
                Thread.sleep(2000);
            } catch (InterruptedException e) {}
            System.out.println(Thread.currentThread().getName()+ " Exited ∇");
        }finally {
            lock.unlock();
        }
    }
}
public class Reentrant_Lock{
    public static void main(String[] args) throws Exception {
        Count_1 c1 = new Count_1();

        Thread t1 = new Thread(()-> c1.f1(), "Thread 1");
        Thread t2 = new Thread(()-> c1.f1(), "Thread 2");
        Thread t3 = new Thread(()-> c1.f1(), "Thread 3");
        t1.start();
        t2.start();
        t3.start();

    }


}
