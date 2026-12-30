package Arrays;
import java.util.*;
public class SortanArrayof012 {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++) a[i]=s.nextInt();
        int c0=0,c1=0,c2=0;
        for(int i=0;i<n;i++){
            if(a[i]==0) c0++;
            else if(a[i]==1) c1++;
            else c2++;
        }
        int idx=0;
        while(c0-->0){
            a[idx++]=0;
        }while(c1-->0){
            a[idx++]=1;
        }while(c2-->0){
            a[idx++]=2;
        }
        for(int num:a) System.out.print(num+" ");
        s.close();
    }
}
