package basic;

import java.util.Scanner;

public class rotate_number {
    public static void main(String[] args) {
        Scanner s =new Scanner(System.in);
        System.out.println("num:");
        int n =s.nextInt();
        System.out.println("rotation:");
        int r = s.nextInt();
        int temp =n;
        int c=0;
        while(n>0){
            c++;
            n/=10;
        }
        r=r%c;
        int right=temp%((int)Math.pow(10, r));
        int left=temp/(int)Math.pow(10, r);

        int sum=right*(int)Math.pow(10, c-r)+left;
        System.out.println(sum);
    }
}
