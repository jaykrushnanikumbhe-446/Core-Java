package MultiThereading.ExecuterServises;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecuteDemo {
    public static void main(String[] args) {
        ExecutorService ex =
                Executors.newFixedThreadPool(2);
        for (int i = 1; i <= 20; i++) {
            int task = i;
            //Here we submit the task to pool
            ex.execute(()->{
                System.out.println("Task "+ task + " "+
                        Thread.currentThread().getName());
            });
            try{
                Thread.sleep(900);
            } catch (InterruptedException e) {
            }
        }
        ex.shutdown();
    }
}
