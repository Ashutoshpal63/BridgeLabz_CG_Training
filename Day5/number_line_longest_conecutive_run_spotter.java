package Bridge_lab.Day5;
import java.util.*;
public class number_line_longest_conecutive_run_spotter {
    public static void main(String[] args){
        int arr[]={100,4,200,1,3,2};
        Arrays.sort(arr);
        int len=1;
        int max=1;
        for(int i=1;i<5;i++){
            if(arr[i]==arr[i-1]+1){
                len++;
            }
            else{
                len=1;
            }
            max=Math.max(max,len);
        }
        System.out.println(max);
    }
}
