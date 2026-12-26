package Arrays;
import java.util.*;
public class MatrixInSpiralManner {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n1=s.nextInt();
        int n2=s.nextInt();
        int[][] grid=new int[n1][n2];
        for(int i=0;i<n1;i++){
            for(int j=0;j<n2;j++){
                grid[i][j]=s.nextInt();
            }
        }
        int top=0,bottom=n1-1,left=0,right=n2-1;
        ArrayList<Integer> res=new ArrayList<>();
        while(top<=bottom&&left<=right){
           for(int i=left;i<=right;i++){
            res.add(grid[top][i]);
           }
           top++;
           for(int i=top;i<=bottom;i++){
            res.add(grid[i][right]);
           }
           right--;
           if(top<=bottom){
            for(int i=right;i>=left;i--){
                res.add(grid[bottom][i]);
            }
            bottom--;
           }
           if(left<=right){
            for(int i=bottom;i>=top;i--){
                res.add(grid[i][left]);
            }
            left++;
           }
        }
        System.out.println(res);
        s.close();
    }
}
