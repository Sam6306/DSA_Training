package Arrays;

//import java.util.Arrays;
import java.util.Scanner;

public class sumarr {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int[] arr = new int[5];
            System.out.print("enter element:");
            for(int i=0;i< arr.length;i++){
                arr[i]= sc.nextInt();
            }
            int sum=0;
            int max=arr[0];
            int pro=1;
            int min=arr[0];
            for(int i=0;i< arr.length;i++){
                sum += arr[i];
                pro*=arr[i];
                if(arr[i]>max)
                    max=arr[i];
                if(arr[i]<min) min=arr[i];
            }
            System.out.println("sum:" + sum);
            System.out.println("max:" + max);
            System.out.println("product:" + pro);
            System.out.println("min:" + min);
        }
}
