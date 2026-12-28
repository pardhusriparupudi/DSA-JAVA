package Arrays;
import java.util.*;
public class RotateMatrixby90 {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n1=s.nextInt();
        int n2=s.nextInt();
        int[][] a=new int[n1][n2];
        for(int i=0;i<n1;i++){
            for(int j=0;j<n2;j++){
                a[i][j]=s.nextInt();
            }
        } 
        for(int i=0;i<n1;i++){
            for(int j=i+1;j<n2;j++){
                int temp=a[i][j];
                a[i][j]=a[j][i];
                a[j][i]=temp;
            }
        }
        for(int i=0;i<n1;i++){
            int left=0;
            int right=n1-1;
            while(left<right){
               int temp=a[i][left];
               a[i][left]=a[i][right];
               a[i][right]=temp;
               left++;
               right--;
            }
        }
        for(int[] row:a){
            for(int num:row){
                System.out.print(num+" ");
            }
            System.out.println();
        }
        s.close();
    }
}
