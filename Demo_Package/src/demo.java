import OOps.Modifiers_Demo.Demo.Car;

public class demo {
    static class Using extends Car{
        void meth(){
            System.out.println(Name);
            System.out.println(Model);
            System.out.println(Color);
            System.out.println(Price);
        }
    }
    public static void main(String[] args) {
        Using C = new Using.();
        C.meth();

    }
}
