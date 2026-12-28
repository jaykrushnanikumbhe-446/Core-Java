package MultiThereading.InterThreadCommunication;

public class ProduceConsumeProblem {
    public static void main(String[] args) {
        Box box = new Box();
        Thread t1 = new Thread(()->{
            for (int i=0; i<=20; i++) {
                try {
                    Thread.sleep(100);
                } catch (Exception e) {
                }
                box.producer(i);
            }
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i <= 20; i++) {
                try {
                    Thread.sleep(70);
                } catch (Exception e) {
                }
                box.comsumer();

            }
        });
        t1.start();
        t2.start();
    }
}
class Box{
    Integer item;
    Boolean flag = false;

    void producer(int value){
        item = value;
        flag = true;
        System.out.println("Producer produce the value " + item);
    }

    void comsumer(){
        System.out.println("Consumer consume the value "+ item);
        item = null;
        flag = false;
    }
}