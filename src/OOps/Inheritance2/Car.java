package OOps.Inheritance2;

public class Car extends Vehical{

    private int numberOfDoors;
    private String CarColour;

    public String getCarColour() {
        return CarColour;
    }

    public void setCarColour(String carColour) {
        CarColour = carColour;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        this.numberOfDoors = numberOfDoors;
    }
}
