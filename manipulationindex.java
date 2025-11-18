package Arrays;

import java.util.Scanner;

public class manipulationindex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        System.out.print("enter elements:");
        for(int i=0;i< arr.length;i++){
            arr[i]= sc.nextInt();
        }
        for(int i=0;i< arr.length;i++){
            if(i%2!=0) System.out.print(2*arr[i]+" ");
            else System.out.print((10+arr[i]) + " ");
        }
    }
}
