package Bridge_lab.Day3;
import java.util.Scanner;
public class water_supply_meter_tiered_commercial_bill {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter water usuage");
        int usage=sc.nextInt();
        double charge=0;
        double rebate=0;
        double levy=0;
        if(usage<=20){
            charge=usage*15;
        }
        else if(usage<=50){
            charge=(20*15)+(usage-20)*28;
        }
        else {
            charge=(20*15)+(30*28)+(usage-50)*42;
        }
        if(usage<15){
            rebate=100;
        }
        if(usage>60){
            levy=charge*0.12;
        }
        double total=charge+levy-rebate;
        System.out.printf("Usage Charge : Rs %.2f | Levy (12%%): Rs %.2f | Total: Rs %.2f%n",charge,levy,total);
        sc.close();
    }
}
