package OOps.PolyMorphism;

public class MethodOverRiding2 {
    public static void main(String[] args) {
        add a = new add();

        System.out.println("Enter the Two Numbers :");
        

    }
}
class add{
    public int sum(int a,int b){
        return a+b;
    }
}
class div extends add{
    public int sum(int a,int b){
        return a/b;
    }
}

