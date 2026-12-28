package Practice;

import java.util.*;
public class OneDimentional {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size;
        System.out.println("Enter The size of Array : ");
        size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter the" + size + "in Array");
        for(int i = 0; i< arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("The Elements of Array :");
        for (int j = 0; j < arr.length; j++){
            System.out.println(arr[j]);
        }
        sc.close();
    }
}