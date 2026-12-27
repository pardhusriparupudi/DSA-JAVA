package Arrays;
import java.util.*;
public class PascalTriangle1 {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int r=s.nextInt();
        int c=s.nextInt();
        int n=r-1;
        int k=c-1;
        k=Math.min(k,n-k);
        long ans=1;
        for(int i=0;i<=k-1;i++){
            ans=ans*(n-i)/(i+1);
        }   
        System.out.println(ans);
        s.close();
    }
}
