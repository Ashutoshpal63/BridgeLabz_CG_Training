package Bridge_lab.Day1;
import java.util.Scanner;
public class annual_income_tax_collector {
    public static void main(String[]  args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your annual income");
        double income=sc.nextDouble();
        double base=0;

        if(income >300000){
            base+=(Math.min(income,700000)-300000)*0.05;
        }
        if(income >700000){
            base+=(Math.min(income,1200000)-700000)*0.10;
        }
        if(income>1200000){
            base+=(income-1200000)*0.15;       
        }
        double cess=base*0.04;
        double totaltax=base+cess;
        double netincome=income-totaltax;
        System.out.println("Base Tax: "+base);
        System.out.println("Cess: "+cess);
        System.out.println("Total Tax: "+totaltax);
        System.out.println("Net Income: "+netincome);
    }
}
