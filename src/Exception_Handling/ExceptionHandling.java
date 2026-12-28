package Exception_Handling;


public class ExceptionHandling {
    public static void main(String[] args) {
        try {
            int[] arr = new int[5];
            arr[10] = 50;
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic issue");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index issue: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Some other exception");
        }
//        finally{
//            System.out.println("Ho Gaya");
//        }

    }
}
