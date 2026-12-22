package Bridge_lab.Day4;
import java.util.Scanner;
public class terrain_map_saddle_point_lookout_spotter {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=3;
        int grid[][]=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                grid[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<n;i++){
            int min=grid[i][0];
            int col=0;
            for(int j=1;j<3;j++){
                if(grid[i][j]<min){
                    min=grid[i][j];
                    col=j;
                }
            }
            boolean max=true;
            for(int k=0;k<n;k++){
                if(grid[k][col]>min){
                    max=false;
                    break;
                }
            }
            if(max){
                System.out.println("Saddle Point: "+min+" at (Row "+(i+1)+"Col "+(col+1)+")");
            }
        }
    }
}
