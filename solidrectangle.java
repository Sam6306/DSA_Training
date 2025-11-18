package basic;

import java.util.Scanner;

public class solidrectangle {
    public static void main(String[] args) {
        int r=0;
        int c=0;
        Scanner s = new Scanner(System.in);
        System.out.print("Enter row number:");
        r=s.nextInt();
        System.out.print("Enter column number:");
        c=s.nextInt();
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
}
