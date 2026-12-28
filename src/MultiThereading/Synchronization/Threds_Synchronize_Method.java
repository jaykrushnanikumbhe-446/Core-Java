package MultiThereading.Synchronization;
class Running{
     int run = 0;
     public void increament(){
         run++; // run =  run + 1
     }
    public int getRun() {
        return run;
    }
}
public class Threds_Synchronize_Method {
    public static void main(String[] args) {
        Running r =  new Running();

        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                for(int i =0; i<1000; i++){
                    r.increament();
                }
            }
        });
        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                for(int i =0; i<1000; i++){
                    r.increament();
                }
            }
        });

        t1.start();
        t2.start();
        try{
            t1.join();
            t2.join();
        }catch (Exception e ){

        }
        System.out.println("The Thread Value's : "+r.getRun());
    }
}
