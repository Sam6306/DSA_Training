package Arrays;

import java.util.Scanner;

public class binarysearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("element to search:");
        int k=sc.nextInt();
        int[] a={2,3,6,7,8,9};
        int n=a.length;
        int low=0;
        int high=n-1;
        boolean f=false;
        while (low<=high) {
            int mid = (low + high) / 2;
            if (a[mid] > k) {
                high = mid - 1;
            } else if (a[mid] < k)
                low = mid + 1;
            else {
                System.out.println("position" + " " + (mid+1));
                f=true;
                break;
            }
        }
        if(!f)
            System.out.println("not found");
    }
}