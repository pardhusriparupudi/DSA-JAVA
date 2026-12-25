package Arrays;
import java.util.*;
public class LeadersinAnArray {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++) a[i]=s.nextInt();
        ArrayList<Integer> res=new ArrayList<>();
        if(n>0){
           int maxRight=a[n-1];
            res.add(maxRight);
        for(int i=n-2;i>=0;i--){
            if(a[i]>maxRight){
                 res.add(a[i]);
                 maxRight=a[i];
            } 
        }
    }
        Collections.reverse(res);
        System.out.println(res);
        s.close();
    }
}
