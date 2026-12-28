package OOps.PolyMorphism;

public class MethodOverLoading {
    public static void main(String[] args) {
        Summation S = new Summation();
        System.out.println(S.Sum(24,88));
        System.out.println(S.Sum(98.5f,1.5f));
    }
}
class Summation{
    int Sum(int A, int B){
        return A+B;
    }

    float Sum(float k,float d){
        return k+d;
    }
}