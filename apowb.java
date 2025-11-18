package basic;

import java.util.Scanner;

public class apowb {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("a:");
        int a=sc.nextInt();
        System.out.print("b:");
        int b=sc.nextInt();
        int pow=1;
        for(int i=1;i<=b;i++){
            pow*=a;
        }
        System.out.println("a to pow b:" +pow);

    }
}
