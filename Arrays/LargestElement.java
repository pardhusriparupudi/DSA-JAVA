package Arrays;
import java.util.*;
public class LargestElement {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++) a[i]=s.nextInt();
        int max=a[0];
        for(int num:a){
            if(num>max) max=num;
        }
        System.out.println(max);
        s.close();
    }
}
