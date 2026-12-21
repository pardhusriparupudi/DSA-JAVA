package Arrays;
import java.util.*;
public class LeftRotate {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++) a[i]=s.nextInt();
        for(int i=0;i<n-1;i++){
            int temp=a[i];
            a[i]=a[i+1];
            a[i+1]=temp;
        }
        for(int num:a) System.out.print(num+"");
        s.close();
    }
}
