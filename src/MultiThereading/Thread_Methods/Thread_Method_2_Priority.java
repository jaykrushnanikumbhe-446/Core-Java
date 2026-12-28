package MultiThereading.Thread_Methods;

public class Thread_Method_2_Priority extends Thread {
    @Override
    public void run() {
        for (int i=1; i<=5; i++){
            try{
                Thread.sleep(1000);
                System.out.println(i+ " Thread Cycle Ended");
            } catch (InterruptedException e) {
                System.out.println(e);
            }

        }
    }
    public static void main(String[] args) {

        Thread_Method_2_Priority t1 = new Thread_Method_2_Priority();
        t1.setPriority(MAX_PRIORITY);
        t1.start();
    }
}
