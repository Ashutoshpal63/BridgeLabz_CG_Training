package Bridge_lab.Day2;
import java.util.Scanner;
public class hotel_room_tariff_with_season_weekend_breakfast_rules {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Room Type(S/D/U): ");
        char room=sc.next().charAt(0);
        System.out.println("Enter Number of Nights: ");
        int nights=sc.nextInt();
        System.out.println("Peak Season(YES/NO): ");
        String peak=sc.next();
        System.out.println("Weekend (YES/NO): ");
        String weekend=sc.next();
        System.out.println("Breakfast(YES/NO): ");
        String breakfast=sc.next();
        double baseRate=0;
        if(room=='S'){
            baseRate=2500;
        }
        else if(room=='D'){
            baseRate=4000;
        }
        else if(room=='U'){
            baseRate=7000;
        }
        double nightRate=baseRate;
        if(peak.equalsIgnoreCase("YES")){
            nightRate=nightRate+(nightRate*0.25);
        }
        if(weekend.equalsIgnoreCase("YES")){
            nightRate+=500;
        }
        if(breakfast.equalsIgnoreCase("YES")){
            nightRate+=350;
        }
        double totalBill=nightRate*nights;
        System.out.printf("Nightly Rate: RS %.2f%n", nightRate);
        System.out.printf("%d-Night Total: RS %.2f%n", nights,totalBill);
        sc.close();
    }
}
