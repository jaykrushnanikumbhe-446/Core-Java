package MultiThereading.Synchronization.Locks;

class Count {
    int count;
    public synchronized void  increament(){
        count++;
    }
    public int  getCount(){
        return count;
    }
}
public class IntrinsicLock_Synchronized  {
    public static void main(String[] args) throws Exception{
        Count c = new Count();

        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                for(int i=1; i <=1000; i++ ){
                    c.increament();
                }
            }
        });
        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                for(int i=1; i <=1000; i++ ){
                    c.increament();
                }
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();
        System.out.println("The Value of Two Threads " + c.getCount());
    }
}
