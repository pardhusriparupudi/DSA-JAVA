import java.util.*;
public class pattern20 {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        for(int i=1;i<=2*n-1;i++){
            int stars=i<=n?i:2*n-i;
            for(int j=1;j<=stars;j++){
                System.out.print("*");
            }
                for(int j=1;j<=2*(n-stars);j++){
                    System.out.print(" ");
            }
            for(int j=1;j<=stars;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        s.close();
    }
}
