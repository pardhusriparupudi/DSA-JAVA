package Arrays;
import java.util.*;
public class FourSum {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++) a[i]=s.nextInt();
        int target=s.nextInt();
        Arrays.sort(a);
        ArrayList<ArrayList<Integer>> res=new ArrayList<>();
        for(int i=0;i<n-3;i++){
             if(i>0 && a[i]==a[i-1]) continue;
            for(int j=i+1;j<n-2;j++){
                if(j>i+1 && a[j]==a[j-1]) continue;
                int left=j+1;
                int right=n-1;
                while(left<right){
                    int sum=a[i]+a[j]+a[left]+a[right];
                    if(sum<target){
                        left++;
                    }else if(sum>target){
                        right--;
                    }else{
                        ArrayList<Integer> row=new ArrayList<>();
                        row.add(a[i]);
                        row.add(a[j]);
                        row.add(a[left]);
                        row.add(a[right]);
                        res.add(row);
                        left++;
                        right--;
                        while(left<right && a[left]==a[left-1]) left++;
                        while(left<right && a[right]==a[right+1]) right--;
                    }
                }
            }
        }
        System.out.println(res);
        s.close();
    }
}
