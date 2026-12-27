package Arrays;
import java.util.*;
public class GeneratePascalTriangle {
  public static void main(String[] args){
    Scanner s=new Scanner(System.in);
    int n=s.nextInt();
    ArrayList<ArrayList<Integer>> res=new ArrayList<>();
    for(int i=0;i<n;i++){
        ArrayList<Integer> row=new ArrayList<>();
        for(int j=0;j<=i;j++){
            if(j==0||j==i) row.add(1);
            else {
                int value=res.get(i-1).get(j-1)+res.get(i-1).get(j);
                row.add(value);
            }
        }
        res.add(row);
    }
    for(ArrayList<Integer> p:res) System.out.println(p);
    s.close();
  }  
}
