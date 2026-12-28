package MultiThereading.ExecuterServises;

import java.util.concurrent.*;

public class SubmitDemo {
    public static void main(String[] args) {
        ExecutorService ex =
                Executors.newFixedThreadPool(2);

        for (int i = 1; i <= 20; i++) {
            int task = i;
            ex.submit(()->{
                System.out.println("Task " + task +
                        Thread.currentThread().getName());
            });
            try{
                Thread.sleep(700);
            }catch (Exception e){}
        }
        ex.shutdown();
    }
}
