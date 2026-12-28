package Exception_Handling;

public class ExceptionHandling2 {
    public static void main(String[] args) {
        try {
            System.out.println("A");
            System.out.println(10 / 0);
            System.out.println("B");
        }
        catch (ArithmeticException e){
            System.out.println("C");
        }
        System.out.println("D");
    }
}
