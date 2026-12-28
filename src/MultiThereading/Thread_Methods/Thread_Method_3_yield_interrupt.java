package MultiThereading.Thread_Methods;

class Press extends Thread{
    @Override
    public void run() {
        for (int i = 0; i<=5; i++){
            System.out.println("Point on 1");
            Thread.yield();
        }
    }
}
class Press2 extends Thread{
    @Override
    public void run() {
        for (int i = 0; i<=5; i++){
            System.out.println("Point on 2 " );
        }
    }
}
public class Thread_Method_3_yield_interrupt {
    public static void main(String[] args) {
        Press t3 = new Press();
        Press2 t4 = new Press2();
        t3.start();
        try{
            t3.yield();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        t3.interrupt();
        t4.start();
    }
}
