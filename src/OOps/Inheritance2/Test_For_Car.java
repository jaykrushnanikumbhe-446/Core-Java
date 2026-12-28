package OOps.Inheritance2;

import java.util.Scanner;

public class Test_For_Car {
    public static void main(String[] args) {
        Car C = new Car();

        Scanner c = new Scanner(System.in);

        System.out.println("Enter The Brand Name Car ");
        String br = c.nextLine();
        C.setBrand(br);

        System.out.println("Enter The Speed Of the Car ");
        int sp = c.nextInt();
        C.setSpeed(sp);

        System.out.println("Enter How Many Doors you want in Car ");
        int cd = c.nextInt();
        C.setNumberOfDoors(cd);

        System.out.println("Enter The Colour Of the Car ");
        String cc = c.nextLine();
        C.setCarColour(cc);

        System.out.println("Brand Name " + C.getBrand());
        System.out.println("The Max Speed of the Car " + C.getSpeed());
        System.out.println("The No. of doors in car " + C.getNumberOfDoors());
        System.out.println("The Car Colour Is the "+ C.getCarColour());
    }

}
