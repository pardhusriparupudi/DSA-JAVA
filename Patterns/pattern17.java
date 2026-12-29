import java.util.*;
public class pattern17 {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            char ch='A';
            for(int j=0;j<=i;j++){
                System.out.print(ch);
                ch++;
            }
            ch-=2;
            for(int j=0;j<i;j++){
                System.out.print(ch);
                ch--;
            }
            System.out.println();
        }
        s.close();
    }
}
