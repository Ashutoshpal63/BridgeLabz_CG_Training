package Bridge_lab.Day3;
import java.util.Scanner;
public class train_arrival_24hour_time_addition_with_the_day_wrap {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter departure hour");
        int hour=sc.nextInt();
        System.out.println("Enter departure minute");
        int min=sc.nextInt();
        System.out.println("Enter Travel Duration");
        int duration=sc.nextInt();
        int totalMinutes=(hour*60)+min+duration;
        int days=totalMinutes/(60*24);
        int remainingMin=totalMinutes%(60*24);
        int arrivalHour=remainingMin/60;
        int arrivalMin=remainingMin%60;
        System.out.printf("Departure: %02d:%02d (+%d day)%n",arrivalHour,arrivalMin,days);
        sc.close();
    }
}
