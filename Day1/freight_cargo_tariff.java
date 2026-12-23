package Bridge_lab.Day1;
import java.util.Scanner;
public class freight_cargo_tariff {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Zone, Weight, Hazardous, Priority:");
        char zone = sc.next().toUpperCase().charAt(0);
        double weight = sc.nextDouble();
        boolean hazardous = sc.nextBoolean();
        boolean priority = sc.nextBoolean();
        double rate=0;
        switch(zone){
            case 'N':
                rate=12;
                break;
            case 'S':
                rate=15;
                break;
            case 'E':
                rate=18;
                break;
            case 'W':
                rate=14;
                break;
            default:
                System.out.println("Invalid Zone");
                return;
        }
        double base=weight*rate;
        double fee=0;
        if(weight>50){
            fee=base*0.10;
        }
        double hazardfee=hazardous?500:0;
        double total=base+fee+hazardfee;
        if(priority){
            total*=1.25;
        }
        System.out.println("Zone Base Charge: "+base);
        System.out.println("Heavy Fee: "+fee);
        System.out.println("Hazardous Fee: "+hazardfee);
        System.out.println("Total Charge: "+total);
    }
}
