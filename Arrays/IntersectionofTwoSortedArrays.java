package Arrays;
import java.util.*;
public class IntersectionofTwoSortedArrays {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n1=s.nextInt();
        int n2=s.nextInt();
        int[] a=new int[n1];
        int[] b=new int[n2];
        for(int i=0;i<n1;i++) a[i]=s.nextInt();
        for(int i=0;i<n2;i++) b[i]=s.nextInt();
        ArrayList<Integer> res=new ArrayList<>();
        int i=0,j=0;
        while(i<n1&&j<n2){
            if(a[i]<b[j]){
                i++;
            }else if(a[i]>b[j]){
                j++;
            }else{
                res.add(a[i]);
                i++;
                j++;
            }
        }
        System.out.println(res);
        s.close();
    }
}
