package OOps.Abstraction_Interface;
import java.util.Scanner;

interface addition{
     int add(int a, int b);
     int sub(int c, int f);
}
class cal implements addition{
    public int add(int a, int b){  //Make sure always public that overridden methods
        return a+b;
    }
    public int sub(int c,int f){   //Make sure always public that overridden methods
        return c-f;
    }
}
public class InterFace {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        cal sc = new cal();

        System.out.println("Enter The Two numbers");
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        System.out.println("The Addition of Two numbers :" +sc.add(a,b));
        System.out.println("The Substraction of Two numbers :" +sc.sub(a,b));


    }
}
