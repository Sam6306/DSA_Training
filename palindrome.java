package basic;

import java.util.Scanner;

public class palindrome {
    public static boolean pal(int x) {
        int temp=x;
        int len=0;
        int rev=0;
        while(temp!=0){
            temp/=10;
            len++;

        }
        temp=x;
        if(temp>0){
            for(int i=0;i<len;i++){
                int rem;
                rem=temp%10;
                rev= (rev*10)+rem;
                temp/=10;

            }
            if(rev==x) return true;
            else return false;

        }
        return false;
    }
    public static void main(String[] args) {
        int x;
        Scanner s = new Scanner(System.in);
        x=s.nextInt();
        boolean res=pal(x);
        System.out.println(res);


    }
}
