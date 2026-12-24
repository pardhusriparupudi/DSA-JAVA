package Arrays;
import java.util.*;
public class MajorityElement1 {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++) a[i]=s.nextInt();
        int curr=0;
        int count=0;
        for(int i=0;i<n;i++){
            if(count==0) curr=a[i];
            if(a[i]==curr) count++;
            else count--;
        }
        System.out.println(curr);
        s.close();
    }
}
