package Arrays;

import java.util.ArrayList;
import java.util.Collections;

public class addone {
    public static void main(String[] args) {

        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(3);
        arr.add(5);
        arr.add(2);
        arr.add(0);
        arr.add(7);
        System.out.println(arr);
        int s1=arr.size();
        ArrayList<Integer> arr2 = new ArrayList<>();
        arr2.add(9);
        arr2.add(2);
        arr2.add(1);
        int s2=arr2.size();

        System.out.println(arr2);
        ArrayList<Integer> ans = new ArrayList<>();
        int i=s1-1;
        int j=s2-1;
        int c=0;
        int sum=0;
        while(i>=0||j>=0||c>0){
            if(arr.get(i)+arr2.get(j)<=9){
                sum+=arr.get(i)+arr2.get(j);
                ans.add(sum);
            }
             else {
                sum+=arr.get(i)+arr2.get(j)+c;
                c=1;
                ans.add(sum%10);
            }


                 i--;
             if(j==0) break;
             else  j--;


        }
        Collections.reverse(ans);
        System.out.println(ans);

    }
}

