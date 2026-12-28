package MultiThereading.InterThreadCommunication;

public class NOTIFYALL{
    public static void main(String[] args) {
        Box_4 box4 = new Box_4();
        Thread t1 = new Thread(()->{
            for (int i = 1; i <= 20; i++) {
                try{
                    Thread.sleep(500);
                    box4.producer(i);
                } catch (InterruptedException e) {
                }
            }
        });
        Thread t2 = new Thread(()->{
            for (int i = 1; i <=20; i++) {
                try{
                    Thread.sleep(1000);
                    box4.consumer();
                } catch (InterruptedException e) {
                }
            }
        });
        t1.start();
        t2.start();
    }
}

class Box_4{
    Integer item;
    boolean flag = false;
    synchronized void producer(int value) throws InterruptedException{
        while(flag == true){
            wait();
        }
        item = value;
        flag = true;
        System.out.println("Producer produces " + item);
        notifyAll();
    }
    synchronized void consumer() throws InterruptedException{
        while (flag == false){
            wait();
        }
        System.out.println("Consumer consumes " + item);
        item = null;
        flag = false;
        notifyAll();
    }
}