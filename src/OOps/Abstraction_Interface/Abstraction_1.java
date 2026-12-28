package OOps.Abstraction_Interface;

abstract class Parent{
   abstract void add(int a, int b);
    abstract void sub(int d, int f);
}
class  child1 extends  Parent{
    @Override
    void add(int a, int b) {
        System.out.println(a+b);
    }
    @Override
    void sub(int a, int f){
        System.out.println(a-f);
    }
}
public class Abstraction_1 {
    public static void main(String[] args) {
        child1 sc = new child1();
        sc.add(3,7);
        sc.add(10,30);
    }
}
