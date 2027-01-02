package BasicMath;
import java.util.*;
public class PalindromeNumber {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int temp=n;
        int rev=0;
        while(n>0){
            rev=rev*10+n%10;
            n/=10;
        }
        if(temp==rev) System.out.println("True");
        else System.out.println("False");
        s.close();
    }
}
