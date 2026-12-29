package MultiThereading.Runnable;

class A implements Runnable{
    @Override
    public void run() {
        int a = 1;
        while (a <= 10) {
            System.out.println("Thread 1"); //Task
            a++;
        }
    }
}
class B implements Runnable{
    @Override
    public void run() {
        int a = 1;
        while (a <= 10) {
            System.out.println("Thread 2"); //Task
            a++;
        }
    }
}
public class Runnable_Demo {
    public static void main(String[] args) {
        A t1 = new A();
        B t2 = new B();

        Thread thread1 = new Thread(t1);
        Thread thread2 = new Thread(t2);

        thread1.start();
        thread2.start();

    }
}
