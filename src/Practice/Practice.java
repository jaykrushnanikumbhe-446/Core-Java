package Practice;

public class Practice {
    public static void main(String[] args) {
        Runnable r1 = (()->{
            for (int i = 1; i <= 10; i++) {
                System.out.println("Task " + i + Thread.currentThread().getName());
            }
        });
        Thread t1 = new Thread(r1);
        t1.setName(" Printer");
        t1.start();
    }
}
