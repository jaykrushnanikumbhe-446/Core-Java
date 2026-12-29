package MultiThereading.Thread_Methods;

class Thread1 implements Runnable{
    @Override
    public void run() {
        int a = 10;
        while (a<=10){
            System.out.println("Hi "+ this.getClass().getName());
            a++;
        }
    }
}
class Thread2 implements Runnable {
    @Override
    public void run() {
        int a = 1;

        while (a<=10){
            System.out.println("Hello "+ this.getClass().getName());
            a++;
        }
    }
}
class Thread3 implements Runnable {
    @Override
    public void run() {
        int a = 1;
        while (a<=10){
            System.out.println("How Are You "+ this.getClass().getName());
            a++;
        }

    }
}
public class Thread_Priority {
    public static void main(String[] args) {
        Thread1 t1 = new Thread1();
        Thread2 t2 = new Thread2();
        Thread3 t3 = new Thread3();
        System.out.println();

        Thread obj1 = new Thread(t1);
        Thread obj2 = new Thread(t2);
        Thread obj3 = new Thread(t3);

        //Setting The Priority of the Threads

        obj1.setPriority(Thread.MIN_PRIORITY);  //Priority of This  Thread 1
        obj2.setPriority(Thread.NORM_PRIORITY); //Priority of This  Thread 5
        obj3.setPriority(Thread.MAX_PRIORITY); //Priority of This  Thread 10

        obj1.start();
        obj2.start();
        obj3.start();
    }
}
