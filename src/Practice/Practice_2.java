package Practice;

public class Practice_2 {
    public static void main(String[] args) {
        Thread t1 = new Thread(()->{
            for (int i = 0; i <= 10; i++) {
                System.out.println("Task " + i + Thread.currentThread().getName());
            }
        });
        t1.setName(" Printer");
        t1.start();
    }
}
