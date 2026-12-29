package MultiThereading.Thread;

class MyThread1 extends Thread{
    @Override
    public void run(){
        for (int i = 0; i <= 5; i++) {
            System.out.println("Away From Home "+ i+"Km\n");
        }
    }
}
class MyThread2 extends Thread{
    @Override
    public void run(){
        for (int i = 1; i <= 5; i++) {
            System.out.println("Working"+ i+"Hours\n");
        }
    }
}
public class Thread_Demo {
    public static void main(String[] args) {
        MyThread1  t1 = new MyThread1();
        MyThread2  t2 = new MyThread2();

        t1.start();
        try{
            t2.sleep(3000);
        }catch (InterruptedException e){
            e.fillInStackTrace();
        }
        t2.start();
    }
}
