package Arrays;
import java.util.*;
public class NextPermutation {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++) a[i]=s.nextInt();
        int pivot=-1;
        for(int i=n-2;i>=0;i--){
            if(a[i]<a[i+1]) {
                pivot=i;
                break;
            }
        }
        if(pivot==-1) {
            reverse(a,0,n-1);
        }else{
       for(int j=n-1;j>pivot;j--){
        if(a[j]>a[pivot]){
            int temp=a[j];
            a[j]=a[pivot];
            a[pivot]=temp;
            break;
        }
      }
     reverse(a,pivot+1,n-1);
    }
    for(int num:a)System.out.print(num+" ");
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
