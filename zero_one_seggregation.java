package Arrays;

import java.util.Scanner;

public class zero_one_seggregation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array:");
        int n=sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int zero=0;
        int one=0;
        for(int e:a){
            if(e==0) zero++;
            else one++;
        }
        System.out.println("zeroes:" + zero);
        System.out.println("ones:" + one);
        for(int i=0;i<zero;i++){
            a[i]=0;
        }
        for(int i=zero;i<n;i++){
            a[i]=1;
        }
        System.out.print("array:");
        for(int e:a){
            System.out.print(e + " ");
        }

    }
}
