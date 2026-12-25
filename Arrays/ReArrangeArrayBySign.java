package Arrays;
import java.util.*;
public class ReArrangeArrayBySign {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++) a[i]=s.nextInt();
        int[] ans=new int[n];
        int pos=0,neg=1;
        for(int num:a){
            if(num>0) {
             ans[pos]=num;
             pos+=2;
            }else if(num<0){
                ans[neg]=num;
                neg+=2;
            }
        }
        for(int num:ans) System.out.print(num+" ");
        s.close();
    }
}
