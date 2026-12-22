package Arrays;
import java.util.*;
public class RemoveDuplicates {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++) a[i]=s.nextInt();
        int j=0;
        for(int i=1;i<n;i++){
            if(a[i]!=a[j]){
                j++;
                a[j]=a[i];
            }
        }
        int count=j+1;
        System.out.println(count);
        for(int i=0;i<count;i++) System.out.print(a[i]+" ");
        s.close();
    }
}
