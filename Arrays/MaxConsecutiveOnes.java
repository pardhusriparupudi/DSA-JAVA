package Arrays;
import java.util.*;
public class MaxConsecutiveOnes {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++) a[i]=s.nextInt();
        int maxLen=0;
        int currLen=0;
        for(int num:a){
            if(num==1){
                currLen++;
                maxLen=Math.max(maxLen,currLen);
            } else {
                currLen = 0;
            }
        }
        System.out.println(maxLen);
        s.close();
    }
}
