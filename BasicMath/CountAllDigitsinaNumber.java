package BasicMath;
import java.util.*;
public class CountAllDigitsinaNumber {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int num=s.nextInt();
        long n=Math.abs((long)num);
        int c=0;
        do{
            c++;
            n/=10;
        }
        while(n>0);
        System.out.println(c);
        s.close();
    }
}
