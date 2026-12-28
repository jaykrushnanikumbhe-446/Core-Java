package MultiThereading.ExecuterServises;

import java.util.concurrent.*;

public class ShutdownDemo {
    public static void main(String[] args) {

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

            for (int i = 1; i <= 3; i++) {
                int task = i;

                executor.execute(() -> {
                    System.out.println("Task " + task + " Running");
                });
            }

            executor.shutdown();
            try{
                Thread.sleep(900);
                System.out.println("Executor Shutdown Called");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

