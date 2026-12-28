package OOps.PolyMorphism;
class Company {

    public void Model(){
        System.out.println("Phone Model is 17 Pro Max");
    }
    public void Color() {
        System.out.println("Phone Colour is Cosmic Orange");
    }

}
class MyPhone extends Company{

    public void PhonePrice() {
        System.out.println("Phone Price is 150K");
    }

    @Override
    public void Color() {
        System.out.println("Phone Colour Are Multiple But Final Will reveal Soon!!!!");
    }
    public void Camera(){
        System.out.println("100 Mega Pixel ");
    }


}

public class MethodOverRiding1 {
    public static void main(String[] args) {

        MyPhone obj = new MyPhone();
        obj.Color();


    }
}

