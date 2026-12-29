package MultiThereading.Runnable;

class Run {
    Runnable obj1 = () -> {
        int a = 1;
        while (a <= 10) {
            System.out.println("Thread 1 is Running");
            a++;
        }
    };
}
public class Runnable_Lambda {
    public static void main(String[] args) {
      Run c = new Run();
      Thread t1 = new Thread(c.obj1);
               //here we store he runnable data
        Runnable obj2 = ()-> { //Lambda Function
            int a = 1;
            while (a <= 10) {
                System.out.println("Thread 2 is Running"); //Task
                a++;
            }
        };

        obj2.run();
        Thread t2 = new Thread(obj2); // Converting Object Into Thread

        t1.start();
        t2.start();

    }
}
