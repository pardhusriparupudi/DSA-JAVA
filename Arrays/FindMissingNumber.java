package Arrays;
import java.util.*;
public class FindMissingNumber {
    public static void main(String[] pardhu){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++) a[i]=s.nextInt();
        Arrays.sort(a);
        int sum1=(n*(n+1))/2;
        int sum2=0;
        for(int i=0;i<n;i++){
           sum2+=a[i];
        }
        System.out.println(sum1-sum2);
        s.close();
    }
}