package methods;

import java.util.Scanner;

public class builtin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("a:");
        int a=sc.nextInt();
        System.out.print("b:");
        int b=sc.nextInt();
        System.out.print("c:");
        int c=sc.nextInt();
        System.out.println("max:"+ Math.max(Math.max(a,b), c));
        // if (Math.max(a,b)>c)
        //     System.out.println("max:"+ Math.max(a,b));
        // else
        //     System.out.println("max:"+ c);

    }
}
