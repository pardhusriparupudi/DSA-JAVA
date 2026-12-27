package Arrays;
import java.util.*;
public class PascalTriangle2 {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        long value=1;
        ArrayList<Long> res=new ArrayList<>();
        for(int i=0;i<n;i++){
            res.add(value);
            value=value*(n-i-1)/(i+1);
        }
        System.out.println(res);
        s.close();
    }
}
