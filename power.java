package recursion;

public class power {
    static int powerr(int num,int pow){
        if(pow==0)
            return 1;
        int sres=powerr(num, pow-1);
        int res=sres*num;
        return res;
    }
    static void powerr(int num, int pow,int res){
        if(pow==0) {
            System.out.println(res);
            return;
        }

        powerr(num,pow-1,res*num);

    }

    public static void main(String[] args) {
        System.out.println(powerr(2, 5));
    }
}
