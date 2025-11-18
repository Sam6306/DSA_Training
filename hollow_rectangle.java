package basic;

import java.util.Scanner;

public class hollow_rectangle {
    public static void main(String[] args) {
        int r=3;
        int c=5;

        for(int i=1;i<r+1;i++){
            for(int j=1;j<c+1;j++){
                if(i==1||i==r||j==1||j==c)
                    System.out.print("*"+" ");
                else
                   System.out.print(" ");
            }
            System.out.println();
        }

    }
}
