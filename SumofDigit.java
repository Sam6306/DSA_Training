package recursion;

public class SumofDigit {
    static int sum(int num){
        if(num==0)
            return 0;
       // int summ=sum(num/10);
        //return summ+num%10;
        return sum(num/10)+num%10;
    }
    static void sum(int num,int summ){
        if(num==0) {
            System.out.println(summ);
            return;
        }
        int dig=num%10;
        sum(num/10,summ+dig);
    }

    public static void main(String[] args) {
        sum(123,0);
        System.out.println(sum(123));
    }

}
