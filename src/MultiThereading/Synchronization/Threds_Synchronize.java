package MultiThereading.Synchronization;

class Count {
    int count;

    public synchronized void increament(){
        count++; // count = count + 1
    }
    public int getCount(){
        return count;
    }
}
public class Threds_Synchronize {
    public static void main(String[] args) throws Exception {

        Count c = new Count();

       Thread t1 = new Thread(new Runnable() {
           @Override
           public void run() {
               for (int i=1; i<=1000; i++){
                   c.increament();
               }
           }
       });
       Thread t2 = new Thread(new Runnable() {
           @Override
           public void run() {
               for (int i=1; i<=1000; i++){
                   c.increament();
               }
           }
       });

        t1.start();
        t2.start();

        t1.join();
        t2.join();
        System.out.println(c.getCount());


    }
}
