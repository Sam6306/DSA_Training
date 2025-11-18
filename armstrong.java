package recursion;

public class armstrong {
    static int pow(int num,int pow){
        if(pow==0)
            return 1;
        return pow(num,pow-1)*num;
    }

    static int count(int num){
        if(num==0)
            return num;
        return 1+count(num/10);
    }
    static int countarm(int range){
        if(range==0)
            return 0;
        boolean result=isarm(range, range, 0, count(range));
        int c=countarm(range-1);

        if (result)
            c++;
        return c;

    }
    static boolean isarm(int num,int org,int sum,int totaldig){
        if(num==0){
            return sum==org;
        }
        int lastdig=num%10;
        sum=sum+pow(lastdig,totaldig);
        return isarm(num/10, org, sum, totaldig);


    }


    public static void main(String[] args) {
        System.out.println(countarm(100000));
    }
}
