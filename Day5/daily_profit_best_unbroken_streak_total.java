package Bridge_lab.Day5;
import java.util.Scanner;
public class daily_profit_best_unbroken_streak_total {
    public static void main(String[]  args){
        int[] arr={-2,1,-3,4,-1,2,1,-5};
        int max=arr[0];
        int curr=arr[0];
        for(int i=1;i<arr.length;i++){
            curr=Math.max(curr,curr+arr[i]);
            max=Math.max(curr,max);
        }
        System.out.println(max);
    }
}
