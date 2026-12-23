package Bridge_lab.Day1;
import java.util.Scanner;
public class clock_angle {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter hour and minute");
        int hour =sc.nextInt();
        int min=sc.nextInt();
        if(hour<0 || hour>23 ||min<0 || min>59){
            System.out.println("Invalid input");
            return;
        }
        double hourangle=(hour%12)*30+min*0.5;
        double minangle=min*6;
        double diff=Math.abs(hourangle-minangle);
        double angle=(diff>180)?360-diff:diff;
        System.out.println("Angle between hour and minute hands: " + angle + " degrees");
    }
}
