package MultiThereading.Thread_Methods;

public class Thread_Method_5_GetSetName {
    public static void main(String[] args) {
        Thread r = new Thread(()->{
            for (int i = 0; i <3; i++) {
                System.out.println("Thread is Running....");
            }
            System.out.println("Thread is Stop !");
        });
        r.setName("Worker - 1 "); // We Can Set Whatever name for Our Thread instead default Thread - 0
        System.out.println("Thread Name : " + r.getName());
        r.start();
    }
}
