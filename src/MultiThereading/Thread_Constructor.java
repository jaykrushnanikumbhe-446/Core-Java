package MultiThereading;

class MyThr implements Runnable{
    MyThr(String name){
        System.out.println("The Thread Name is :"+ name);

    }
    @Override
   public void run(){
        System.out.println("");
    }
}
public class Thread_Constructor {
    public static void main(String[] args) {

        MyThr the = new MyThr("");
        Thread t1 = new Thread(the);
        t1.start();
    }
}
