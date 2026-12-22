package Bridge_lab.Day4;
import java.util.Scanner;
public class spiral_clockwise_warehouse_shelf_grid {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=3;
        int[][] grid=new int[n][n];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                grid[i][j]=sc.nextInt();
            }
        }
        int top=0;
        int bottom =n-1;
        int left=0;
        int right=n-1;
        while(top<=bottom && left<=right){
            for(int i=left;i<=right;i++){
                System.out.print(grid[top][i]+" ");
            }
            top++;
            for(int i=top;i<=bottom;i++){
                System.out.print(grid[i][right]+" ");
            }
            right--;
            if(top<=bottom){
                for(int i=right;i>=left;i--){
                    System.out.print(grid[bottom][i]+" ");
                }
                bottom--;
            }
            if(left<=right){
                for(int i=bottom;i>=top;i--){
                    System.out.print(grid[i][left]+" ");
                }
                left++;
            }
        }
        sc.close();
    }
}
