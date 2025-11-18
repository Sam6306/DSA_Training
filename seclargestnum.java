package Arrays;

import java.util.Scanner;

public class seclargestnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        System.out.print("Enter elements:");
        for(int i=0;i<5;i++){
            a[i]=sc.nextInt();
        }
        int max=Integer.MIN_VALUE;
        int smax=Integer.MIN_VALUE;
        for(int i=0;i<5;i++){
           if ( a[i]>max )
               max=a[i];

        }
        for(int i=0;i<5;i++){
            if(a[i]>smax && a[i]!=max)
                smax=a[i];
        }
        System.out.println("second largest element:" + smax);
        System.out.println(" largest element:" + max);

    }
}
