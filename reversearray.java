package Arrays;

import java.util.Scanner;

public class reversearray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        System.out.print("Enter elements:");
        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }
        int n = a.length;
        int i = 0;
        int j = n-1;
        while (i < j) {
            int temp = a[i];
            a[i] = a[j];
            a[j] = temp;
            i++;
            j--;
        }
        System.out.print("reverse array:");
        for (int m = 0; m <5; m++) {
            System.out.print(a[m] + " ");
        }
    }
}
