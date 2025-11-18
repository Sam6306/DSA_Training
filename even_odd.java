package recursion;

public class even_odd {
    static void count(int range, int even,int odd){
        if(range==0) {
            System.out.println("even" +" "+ even + " " +"odd" +" "+  odd);
            return;
        }
        if(range%2==0){
            even++;
        }
        else odd++;
        count(range-1, even, odd);

    }

    public static void main(String[] args) {
        count(100, 0, 0);
    }
}
