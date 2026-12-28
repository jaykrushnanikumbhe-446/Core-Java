package MultiThereading.ExecuterServises;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class First {
    public static void main(String[] args)  {
        ExecutorService executor =
                Executors.newFixedThreadPool(2);

            for (int i = 0; i <= 20; i++) {
                int taskthis = i;
                //Here Execution goes !!
                executor.execute(() -> {
                System.out.println("Task "+ taskthis+
                        " "+ Thread.currentThread().getName());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                });
            }

        executor.shutdown();
    }
}
