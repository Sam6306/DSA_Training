package recursion;

public class rec {
    static void show(int n){
        if(n==0)
            return;
        System.out.println("amit" + n);
        show(n-1);
        System.out.println("srivastava" + n);
    }

    public static void main(String[] args) {
        show(5);
    }
}
