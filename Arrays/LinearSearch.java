package Arrays;
import java.util.*;
class LinearSearch{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++) {
             a[i]=s.nextInt();
        }
        int target=s.nextInt();
        int idx=-1;
        for(int i=0;i<n;i++){
            if(a[i]==target){
                idx=i;
                break;
            }
        }
        System.out.println(idx);
        s.close();
    }
}