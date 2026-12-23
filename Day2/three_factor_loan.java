package Bridge_lab.Day2;
import java.util.Scanner;
public class three_factor_loan {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the credit score, annual income and debt ratio");
        int credit_score=sc.nextInt();
        double annual_income=sc.nextDouble();
        float debt_ratio=sc.nextFloat();
        if(credit_score<600){
            System.out.println("Loan Decision: Rejected");
        }
        else if(credit_score>=750 && debt_ratio<=40){
            System.out.println("Loan Decision: Approved(Prime 9.0 %)");
        }
        else if(credit_score>=600 && credit_score<=749 && debt_ratio<=35 && annual_income>=400000){
            System.out.println("Loan Decision: Approved(Standard 11.5 %)");
        }
        else {
            System.out.println("Loan Decision: Manual Review");
        }
        sc.close();
    }
}
