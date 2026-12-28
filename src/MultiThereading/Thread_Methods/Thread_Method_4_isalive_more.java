package MultiThereading.Thread_Methods;
class mythread {
    Runnable runnable = ()->{
        for (int i =0; i<= 5; i++){
            System.out.println("Thread Is running "+ Thread.currentThread().getName());
        }
    };
}
public class Thread_Method_4_isalive_more {
    public static void main(String[] args) {
        mythread t = new mythread();
        Thread b = new Thread(t.runnable);

        System.out.println("Thread is Live : "+b.isAlive()); //false
        b.start();
        System.out.println("Thread is Live : "+b.isAlive());
        try{
            Thread.sleep(3000);
        }
        catch (InterruptedException e) {
            e.fillInStackTrace();
        }
        System.out.println("Thread is Ended So,");
        System.out.println("Thread is Live : "+b.isAlive()); //false
    }
}
