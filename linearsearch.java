package Arrays;

import java.util.Scanner;

public class linearsearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        System.out.print("Enter elements:");
        for(int i=0;i<a.length;i++)
            a[i]=sc.nextInt();
        System.out.print("element to search:");
        int k=sc.nextInt();
        boolean flag=false;
        int p=0;
        for(int i=0;i<a.length;i++){
            if (a[i]==k){
                flag=true;
                p=i;
                break;
            }
        }
        if(flag) System.out.println("position:" + (p+1));
        else System.out.println("mot present");
    }
}
