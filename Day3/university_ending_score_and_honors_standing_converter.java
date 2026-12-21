package Bridge_lab.Day3;
import java.util.Scanner;
public class university_ending_score_and_honors_standing_converter {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter marks for 3 subjects");
    int marks1=sc.nextInt();
    int marks2=sc.nextInt();
    int marks3=sc.nextInt();
    double percentage=(marks1+marks2+marks3)/3.0;
    double score=percentage/10.0;
    String standing="";
    if(marks1<40 || marks2<40 || marks3<40){
        standing="Fail";
    }
    else if(score>=8.5 && marks1>=50 && marks2>=50 && marks3>=50){
        standing="First Divison with Distinction";
    }
    else if(score>=6.0){
        standing="First Divison";
    }
    else if(score>=4.0){
        standing="Pass";
    }
    else{
        standing="Fail";
    }
    System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n",percentage, score, standing);
    sc.close();
    }
}
