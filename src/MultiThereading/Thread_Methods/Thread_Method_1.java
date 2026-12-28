package MultiThereading.Thread_Methods;
class MyThread extends Thread {
    @Override
    public void run() {
        int a = 1;
        while (a <= 5) {
            System.out.println("My Thread: 1 ");
            a++;
        }
    }
}
class MyThreadtwo extends Thread {
    @Override
    public void run() {
        int a = 1;
        try {
            Thread.sleep(3000);  // Here we use Sleep for sleep the thread
        } catch (InterruptedException e) {
        }
        while (a<= 5){
            System.out.println("My Thread: 2 ");
            a++;
        }

    }
}
public class Thread_Method_1 {
    public static void main(String[] args)  {
        MyThread t1 = new MyThread();
        MyThreadtwo t2 = new MyThreadtwo();

        t1.start();
        t2.start();
        t2.setPriority(Thread.MAX_PRIORITY);

        try {
            t1.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}