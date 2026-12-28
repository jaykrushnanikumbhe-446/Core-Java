package MultiThereading.InterThreadCommunication;

public class SolutionWithNotify {
    public static void main(String[] args) {
        Box_3 box3 = new Box_3();
        Thread t1 = new Thread(()->{
            for (int i = 0; i <= 20; i++) {
                try{
                    Thread.sleep(100);
                    box3.producer(i);
                } catch (InterruptedException e) {
                }
            }
        });
        Thread t2 = new Thread(()->{
            for (int i = 0; i <=20; i++) {
                try{
                    Thread.sleep(100);
                    box3.consumer();
                } catch (InterruptedException e) {
                }
            }
        });
        t1.start();
        t2.start();
    }
}
class Box_3{
   Integer item;
   boolean flag = false;
   synchronized void producer(int value) throws InterruptedException{
       while(flag == true){
           wait();
       }
       item = value;
       flag = true;
       System.out.println("Producer produces" + item);
       notify();
   }
   synchronized void consumer() throws InterruptedException{
       while (flag == false){
           wait();
       }
       System.out.println("Consumer consumes " + item);
       item = null;
       flag = false;
       notify();
   }
}