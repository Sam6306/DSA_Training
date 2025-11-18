package Arrays;

import java.util.Scanner;

public class merge_two_sorted_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array:");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }System.out.print("Enter size of array2:");
        int m = sc.nextInt();
        int[]  b = new int[m];
        System.out.print("Enter elements for second:");
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }
        int[]  c = new int[n+m];
        merge(c,a,b);
        for(int e:c) System.out.print(e+" ");

    }

    /*public static void merge(int[] c,int[] a,int[] b) {
        int i=0,j=0,k=0;
        int n=a.length;
        int m=b.length;
        while(i<n && j<m){
            if(a[i]<b[j])
                c[k++]=a[i++];
            else
                c[k++]=b[j++];
        }
        while(i<n)
            c[k++]=a[i++];
        while(j<m)
            c[k++]=b[j++];

    }*/
    public static void merge(int[] c,int[] a,int[] b) {
        int n = a.length;
        int m = b.length;
        int i = n - 1, j = m - 1, k = n + m - 1;
        while (i >= 0 && j >= 0) {
            if((a[i] > b[j])) {
                c[k--] = a[i--];
            }
            else{
                c[k--] = b[j--];

            }
        }

        while (i >= 0) {
            c[k--] = a[i--];

        }
        while (j >= 0) {
            c[k--] = b[j--];

        }
    }
}
