package Arrays;
import java.util.*;
public class SecondLargest {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++) a[i]=s.nextInt();
        int max=a[0];
        int secondmax=Integer.MIN_VALUE;
        boolean found=false;
        for(int num:a){
            if(num>max){
                secondmax=max;
                max=num;
                found=true;
            }else{
                if(num<max && (!found || num>secondmax)){
                    secondmax=num;
                    found=true;
                }
            }
        }
        System.out.println(found ? secondmax : -1);
        s.close();
    }
}
