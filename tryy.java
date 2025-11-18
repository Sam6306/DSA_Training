package basic;

import java.util.ArrayList;

public class tryy {
    public static void main(String[] args) {
       //String s =null;
        //System.out.println( new Integer("54") + " " + new ArrayList<>() );
        //System.out.println(s);
        String a="ab";
        String b=a;
        System.out.println(a==b);
        String c="ab";
        System.out.println(b==c);
        System.out.println(a==c);
        String d= new String("ab");
        System.out.println(d==a);
        System.out.println(d==c);
        String e=d;
        System.out.println(e==d);
        System.out.println(a==e);




    }
}
