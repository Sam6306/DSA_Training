package recursion;

public class factorial {
    static void fact(int n,int result){
        if(n==1){
            System.out.println(result);
            return;
        }
        System.out.println(result);
        fact(n-1, result*n);
        System.out.println(result);
    }
    public static void main(String[] args) {
        fact(5 ,1);

    }
}
