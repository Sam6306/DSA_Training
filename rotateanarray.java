package Arrays;

import java.util.Scanner;

public class rotateanarray {
    public static void rotatearray(int[] a,int d){
        int n=a.length;
        d %=n;
        rotate(a,0,d-1);
        rotate(a, d,n-1);
        rotate(a,0,n-1);
    }
    public static void rotate(int[] a,int i,int j){
        while(i<j){
            int temp=a[i];
            a[i]=a[j];
            a[j]=temp;
            i++;
            j--;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        System.out.print("Enter elements:");
        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Enter no. of rotation:");
        int d=sc.nextInt() ;
        rotatearray(a,d) ;
        System.out.print("After left rotation:" );
        for (int i = 0; i < 5; i++) {
            System.out.print(a[i]+" " );
        }

    }
}
