package MultiThereading.ExecuterServises;

import java.util.Scanner;
import java.util.concurrent.*;


public class CallableDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ExecutorService executor =
                Executors.newSingleThreadExecutor();

        System.out.println("Enter Two Numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        Callable<Integer> task = () -> {
            return a + b;
        };

        Future<Integer> result = executor.submit(task);

        try {
            System.out.println("The Result "+result.get());
        } catch (Exception e) {
            e.printStackTrace();
        }
        executor.shutdown();
    }
}

