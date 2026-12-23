package Bridge_lab.Day5;
import java.util.Scanner;
public class number_triangle_pascal_rows_builder {
    public static void main(String[] args){
        int row=5;
        int [][]arr=new int[row][row];
        for(int i=0;i<row;i++){
            arr[i][0]=1;
            arr[i][i]=1;
            for(int j=1;j<i;j++){
                arr[i][j]=arr[i-1][j-1]+arr[i-1][j];
            }
        }
        for(int i=0;i<row;i++){
            for(int j=0;j<=i;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
