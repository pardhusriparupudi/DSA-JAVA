package Arrays;
import java.util.*;
public class ThreeSum {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=s.nextInt();
        }
        int t=s.nextInt();
        Arrays.sort(a);
        ArrayList<ArrayList<Integer>> res=new ArrayList<>();
        for(int i=0;i<n-2;i++){
            if(i>0&&a[i]==a[i-1]) continue;
            int left=i+1;
            int right=n-1;
            while(left<right){
            int sum=a[i]+a[left]+a[right];
            if(sum<t) left++;
            else if(sum>t) right--;
            else {
                ArrayList<Integer> row=new ArrayList<>();
                row.add(a[i]);
                row.add(a[left]);
                row.add(a[right]);
                res.add(row);
                int leftVal=a[left];
                int rightVal=a[right];  
                left++;
                right--;
            while(left<right&&a[left]==leftVal) left++;
            while(left<right&&a[right]==rightVal) right--;
        }
    }
}
        System.out.println(res);
        s.close();
    }
}
