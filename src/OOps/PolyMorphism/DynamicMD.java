package OOps.PolyMorphism;

class One {

    public void Greet(int n){
        System.out.println("Hello Every One !!!");
    }
    public void Phone(){
        System.out.println("Phone is Rigging !!!");
    }
}
class Two extends One{

    public void Greet(int b){
        System.out.println("Hello Every Two !!!");
    }
    public void Smartphone(){
        System.out.println("Rigging Smartphone !!!");
    }
}
public class DynamicMD {
    public static void main(String[] args) {
        One obj = new Two();
//        obj.Greet();
        obj.Greet(5);
        obj.Greet(4);
    }
}