package Practice;

import java.util.*;

public class LarNum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size of Array");
        int n = sc.nextInt();

        int[] arr =  new int[n];
        System.out.println("Enter the " + n + " elements: ");

        for(int i = 0; i< arr.length; i++){
            arr[i]=sc.nextInt();
        }

        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;

        for(int j=0; j<arr.length; j++){
            if (largest < arr[j]) {
                largest = arr[j];
            }
            if (smallest> arr[j]){
                smallest = arr[j];
            }
        }
        System.out.println("The Smallest Number in Array is " + smallest);
        System.out.println("The Largest Number in Array is " + largest);
    }
}
