package OOps.Inheritance2;

import java.util.Scanner;

public class Test_For_Bike {
    public static void main(String[] args) {

        Bike B = new Bike();

        Scanner b = new Scanner(System.in);

        System.out.println("Enter The Brand Name Of Bike ");
        String br = b.nextLine();
        B.setBrand(br);

        System.out.println("Enter The Colour Of Bike ");
        String Bic = b.nextLine();
        B.setBikeColour(Bic);

        System.out.println("Enter The Speed Of the Bike ");
        int sp = b.nextInt();
        B.setSpeed(sp);

        System.out.println("The Bike Brand Name is " + B.getBrand());
        System.out.println("The Top Speed of Bike " + B.getSpeed());
        System.out.println("The Bike Colour " + B.getBikeColour());
    }
}
