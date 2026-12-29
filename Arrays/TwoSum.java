package Arrays;
import java.util.*;
public class TwoSum {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++) a[i]=s.nextInt();
        int target=s.nextInt();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            int complement=target-a[i];
            if(map.containsKey(complement)){
                System.out.println(map.get(complement)+" "+i);
                break;
            }else{
                map.put(a[i],i);
            }
        }
        s.close();
    }
}
