package Arrays;
import java.util.*;
public class KadanesAlgorithm {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++) a[i]=s.nextInt();
        int currSum=a[0];
        int maxSum=a[0];
        for(int i=1;i<n;i++){
            currSum=Math.max(a[i],currSum+a[i]);
            maxSum=Math.max(maxSum,currSum);
        }
        System.out.println(maxSum);
        s.close();
    }
}
