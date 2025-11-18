package basic;

import java.util.Scanner;

public class print_digit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number:");
        int num = scanner.nextInt();
        int c=0;
        int temp=num;
        while(temp!=0){
            c++;
            temp/=10;
        }
       int pow=(int) Math.pow(10, c-1);
        while(num>0){
            System.out.println(num/pow);
            num%=pow;
            pow/=10;
        }

    }
}
