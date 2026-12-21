package Bridge_lab.Day3;
import java.util.Scanner;
public class exact_change_coin_and_note_minimum_breakdown {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the paid amount");
        int paid=sc.nextInt();
        System.out.println("Enter the ticket fare");
        int fare=sc.nextInt();
        int change=paid-fare;
        System.out.println("Change Owed: Rs "+change);
        int[] notes={500,200,100,50,20,10,5,2,1};
        for(int num:notes){
            int count=change/num;
            if(count>0){
                System.out.print(num+"x"+count+ " | ");
            }
            change=change%num;
        }
        sc.close();
    }
}
