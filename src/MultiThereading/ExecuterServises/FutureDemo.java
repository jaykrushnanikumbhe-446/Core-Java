package MultiThereading.ExecuterServises;

import java.util.Scanner;
import java.util.concurrent.*;
import java.util.concurrent.*;

public class FutureDemo {
    public static void main(String[] args) {
        Scanner cs = new Scanner(System.in);

        int a , b;

        System.out.println("Enter the two Numbers : "  );
        a = cs.nextInt();
        b = cs.nextInt();

        ExecutorService ex =
                    Executors.newFixedThreadPool(2);

        Future <Integer> result = ex.submit(()->{
            return a * b;
        });

        try{
            System.out.println("The Result " + result.get());
        }catch (Exception e){}

        ex.shutdown();

    }
}
