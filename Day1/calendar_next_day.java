package Bridge_lab.Day1;
import java.util.Scanner;
public class calendar_next_day {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Day,Month,Year");
        int day=sc.nextInt();
        int month=sc.nextInt();
        int year=sc.nextInt();
        int daysInMonth=0;
        if(month==2){
            if(year%4==0 && year%100!=0 || (year%400==0)){
                daysInMonth=29;
            }
            else{
                daysInMonth=28;
            }
        }
        else if(month==4 || month==6 || month==9 || month==11){
            daysInMonth=30;
        }
        else{
            daysInMonth=31;
        }
        if(day>=1 && day<=daysInMonth){
            if(day<daysInMonth){
                day++;
            }
            else{
                day=1;
                if(month==12){
                    month=1;
                    year++;
                }
                else{
                    month++;
                }
            }
        }
        System.out.println("Next Day: "+day+"/"+month+"/"+year);
    }
}
