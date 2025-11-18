package Arrays;

import java.util.Scanner;

public class missingnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        System.out.print("Enter elements:");
        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }
        int n=a.length +1;
        int total=n*(n+1)/2;
        int sum=0;
        for(int i=0;i<a.length;i++){
            sum+=a[i];
        }
        int miss=total-sum;
        System.out.println("Missing number:" + miss);
    }
}
