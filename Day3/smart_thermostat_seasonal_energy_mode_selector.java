package Bridge_lab.Day3;
import java.util.Scanner;
public class smart_thermostat_seasonal_energy_mode_selector {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the current season(S/W): ");
        char season=sc.next().charAt(0);
        System.out.println("Enter the current temprature in Celsius: ");
        double temp=sc.nextDouble();
        String mode="";
        String seasonName="";
        if(season=='S'){
            seasonName="Summer";
            if(temp>28){
                mode="High Cool";
            }
            else  if(temp>=23 && temp<=28){
                mode="Eco Cool";
            }
            else{
                mode="Fan Only";
            }
        }
        else{
            seasonName="Winter";
            if(temp<16){
                mode="High Heat";
            }
            else if(temp>=16 && temp<=22){
                mode="Eco Heat";
            }
            else{
                mode="Fan Only";
            }
        }
        System.out.println("Season: "+seasonName+" | Temp: "+temp+" C -> Mode: "+mode);
        sc.close();
    }
}
