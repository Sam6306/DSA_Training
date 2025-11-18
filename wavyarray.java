package Arrays;
import java.util.Scanner;

public class wavyarray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array:");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i += 2) {
            if (i == n - 1) break;
            int temp = a[i];
            a[i] = a[i + 1];
            a[i + 1] = temp;
        }
        System.out.println("Wavy array:");
        for(int e:a) System.out.print(e +" ");

    }

}
