package basic;

import java.util.Scanner;

public class reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int r =0;
        while(n!=0){
            r*=10;
            r=r+n%10;
            n/=10;
        }
        System.out.println("reverse:"+r);
    }
}
