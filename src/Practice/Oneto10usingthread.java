package Practice;

import java.util.concurrent.Flow;

class Loop implements Runnable{

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Task "+ i );
        }
    }
}
public class Oneto10usingthread {
    public static void main(String[] args) {

        Loop a = new Loop();

        Thread t1 = new Thread(a);

        t1.start();


    }
}
