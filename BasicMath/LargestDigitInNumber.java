package BasicMath;
import java.util.*;
public class LargestDigitInNumber {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int max=0;
        while(n>0){
            int rem=n%10;
            max=Math.max(rem,max);
            n/=10;
        }
        System.out.println(max);
        s.close();
    }
}
