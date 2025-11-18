package basic;

import java.util.Scanner;

public class prime_number {
    public static void main(String[] args) {
        //int c = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number:");
        int num = scanner.nextInt();
//        for(int i=1;i<=num;i++){
//            if(num%i==0)
//                c++;
//        }
//        if(c==2)
//            System.out.println("prime");
//        else
//            System.out.println("not prime");
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                System.out.println("not prime");
                return;

            }
        }
        System.out.println("prime");
    }

}




   /* int c=0;
    int pcount=0;

       while(n>2){
        n--;
        c=0;
        for(int i=2;i<=n;i++){
            if(n%i==0)
                c++;
        }
        if(c==1){
            pcount++;
        }
    }
       return pcount;
}







int pcount=0;

       while(n>2){
         n--;
         int c=0;

        for (int i = 2; i * i <= n; i++) {
           if (n % i == 0)
               c++;
        }

        if(c==0)
            pcount++;

       }
        return pcount;







int pcount = 0;
if(n>2)
pcount++;

for (int i = 3; i < n; i += 2) {
   int c = 0;
   for (int j = 3; j*j <= i; j += 2) {
        if (i % j == 0) {
            c++;
            break;
        }
   }
   if (c == 0)
      pcount++;

}
return pcount;

*/


