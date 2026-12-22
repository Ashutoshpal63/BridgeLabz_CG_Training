package Bridge_lab.Day4;
import java.util.Scanner;
public class gird_90_degree_clockwise_floor_plan_rotator {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=3;
        int grid[][]=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                grid[i][j]=sc.nextInt();
            }
        }
        int rotatedgrid[][]=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                rotatedgrid[j][n-1-i]=grid[i][j];
            }
        }
        System.out.println("Rotated 90 Clockwise: ");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(rotatedgrid[i][j]+" ");
            }
            System.out.println(" ");
        }
        sc.close();
    }
}
