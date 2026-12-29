package Arrays;
import java.util.*;
public class SetMatrixZeroes {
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
        boolean firstRow=false;
        boolean firstCol=false;
        for(int i=0;i<n1;i++){
            if(a[i][0]==0) firstCol=true;
        }
        for(int i=0;i<n2;i++){
            if(a[0][i]==0) firstRow=true;
        }
        for(int i=1;i<n1;i++){
            for(int j=1;j<n2;j++){
                if(a[i][j]==0){
                    a[i][0]=0;
                    a[0][j]=0;
                }
            }
        }
        for(int i=1;i<n1;i++){
            for(int j=1;j<n2;j++){
                  if(a[i][0]==0||a[0][j]==0) a[i][j]=0;
            }
        }
        if(firstRow){
            for(int j=0;j<n2;j++) a[0][j]=0;
        }
        if(firstCol){
            for(int i=0;i<n1;i++) a[i][0]=0;
        }
          for(int i=0;i<n1;i++){
            for(int j=0;j<n2;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
        s.close();
    }
}
