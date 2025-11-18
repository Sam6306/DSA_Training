package basic;

import java.util.Scanner;

public class position {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number:");
        int num = scanner.nextInt();
        int c=0;

        int sum=0;
        while(num>0){
            c++;
            int last=num%10;
            sum+=c*(int)Math.pow(10, last-1);
            num/=10;
        }
        System.out.println(sum);
    }
}
