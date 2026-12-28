package Exception_Handling;

public class Numberformatex {
    public static void main(String[] args) {
        try{
            String s = "1234S";
            int result = Integer.parseInt(s);
            System.out.println("the Result is the " + result);
        }catch(NumberFormatException e){
            System.out.println("The Error is "  + e.getMessage());
        }
    }
}
