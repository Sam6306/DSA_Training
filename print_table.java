package recursion;

public class print_table {
    static void print(int num,int range){
        if(range==0){
           return;
        }
        print(5, range-1 );
        System.out.println(num+"*"+range+"="+(num*range));
    }

    public static void main(String[] args) {
        print(5, 10);
    }
}
