package basic;

import java.util.Scanner;

public class sumrev {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum=0;
        int r=0;
        int t;
        while(n!=0){
            r*=10;
            t=n%10;
            r=r+t;
            n/=10;
            sum+=t;
        }
        System.out.println("reverse:"+r);
        System.out.println( "sum:" + (sum>0?sum:-sum));
    }
}
