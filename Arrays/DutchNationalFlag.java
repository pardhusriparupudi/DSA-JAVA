package Arrays;
import java.util.*;
public class DutchNationalFlag {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++) a[i]=s.nextInt();
        int low=0,mid=0,high=n-1;
        while(mid<=high){
            if(a[mid]==0){
                int temp=a[mid];
                a[mid]=a[low];
                a[low]=temp;
                low++;
                mid++;
            }else if(a[mid]==1){
                mid++;
            }else if(a[mid]==2){
                int curr=a[mid];
                a[mid]=a[high];
                a[high]=curr;
                high--;
            }
        }
        for(int num:a) System.out.print(num+" ");
        s.close();
    }
}
