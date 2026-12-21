package Bridge_lab.Day3;
import java.util.Scanner;
public class parcel_delivery_priority_lane_score_assigner {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Fragile (True/false)");
        boolean fragile=sc.nextBoolean();
        System.out.println("Perishable (True/false)");
        boolean perish=sc.nextBoolean();
        System.out.println("Express (True/false)");
        boolean express=sc.nextBoolean();
        System.out.println("Distance in km");
        int dist=sc.nextInt();
        int priority=0;
        if(fragile) priority+=40;
        if(perish) priority+=50;
        if(express) priority+=30;
        if(dist>200) priority+=20;
        String tier="";
        if(priority>=80){
            tier="Urgent";
        }
        else if(priority>=40){
            tier="Fast";
        }
        else{
            tier="Standard";
        }
        System.out.println("Priority Score: "+priority+" | Tier: "+tier);
        sc.close();
    }
}
