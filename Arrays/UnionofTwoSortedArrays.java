package Arrays;
import java.util.*;
public class UnionofTwoSortedArrays {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n1=s.nextInt();
        int n2=s.nextInt();
        int[] a=new int[n1];
        int[] b=new int[n2];
        for(int i=0;i<n1;i++) a[i]=s.nextInt();
        for(int j=0;j<n2;j++) b[j]=s.nextInt();
        ArrayList<Integer> res=new ArrayList<>();
        int i=0;
        int j=0;
        while(i<n1&&j<n2){
            int num;
            if(a[i]<=b[j]) num=a[i++];
            else num=b[j++];
            if(res.isEmpty()||res.get(res.size()-1)!=num) res.add(num);
        }
        while(i<n1){
            if(res.isEmpty()||res.get(res.size()-1)!=a[i]) res.add(a[i]);
            i++;
        }
        while(j<n2){
            if(res.isEmpty()||res.get(res.size()-1)!=b[j]) res.add(b[j]);
            j++;
        }
        System.out.println(res);
        s.close();
    }
}
