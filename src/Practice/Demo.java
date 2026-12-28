package Practice;
import java.util.*;

class A {
    public int sum(int a , int b){
        return a/b;
    }
}
public class Demo extends A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        A ob = new A();
        System.out.println("Enter The 1st Number ");
        int a = sc.nextInt();
        System.out.println("Enter The 2nd Number ");
        int b = sc.nextInt();

        try{
            System.out.println("The Division of two numbers"+ ob.sum(a,b));
        }catch (ArithmeticException e){
            System.out.println(e.getMessage());
        } catch (Exception i) {
            i.printStackTrace();
        }
    }
}
