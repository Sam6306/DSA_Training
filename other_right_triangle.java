package pattern;

public class other_right_triangle {
    public static void main(String[] args) {
        int  n=5;
        for(int r=1;r<=n;r++){
            for(int c=1;c<=n;c++){
                if(c<n-r+1){
                    System.out.print(" ");
                }
                else System.out.print("* ");

            }
            System.out.println();
        }

    }
}

