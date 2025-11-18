package basic;

import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {
        Scanner s =new Scanner(System.in);
        System.out.println("n length:");
        int n =s.nextInt();
        int f=0;
        int se=1;
        int ne;
        for(int i=1;i<=n;i++){
            ne=f+se;
            System.out.print(f+" ");
            f=se;
            se=ne;
        }

    }
}
