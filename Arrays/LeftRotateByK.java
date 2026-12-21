package Arrays;
import java.util.*;
public class LeftRotateByK {
    public static void  main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
       for(int i=0;i<n;i++) a[i]=s.nextInt();
       int k=s.nextInt();
      if(n>0){
        k=k%n;
        reverse(a,0,k-1);
        reverse(a,k,n-1);
        reverse(a,0,n-1);
      }
      for(int num:a) System.out.print(num+" ");
       s.close();
    }
    public static void reverse(int[] a,int start,int end){
        while(start<end){
            int temp=a[start];
                a[start]=a[end];
                a[end]=temp;
                start++;
                end--;
        }
    }
}
