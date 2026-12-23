package Bridge_lab.Day2;
import java.util.Scanner;
public class quadratic_equation_roots_nature_and_value_finder {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of a");
        double a=sc.nextDouble();
        System.out.println("Enter the value of b");
        double  b=sc.nextDouble();
        System.out.println("Enter the value of c");
        double c=sc.nextDouble();
        double D=(b*b)-(4*a*c);
        if(D>0){
            double root1=(-b+Math.sqrt(D))/(2*a);
            double root2=(-b-Math.sqrt(D))/(2*a);
            System.out.printf("Discriminant: %.2f%n", D);
            System.out.println("Nature : Two Real Roots");
            System.out.printf("Root 1: %.2f | Root 2: %.2f%n", root1, root2);
        }
        else if(D==0){
            double root=(-b)/(2*a);
            System.out.printf("Discriminant: %.2f%n", D);
            System.out.println("Nature : One Real Root");
            System.out.printf("Root: %.2f%n", root);
        }
        else{
            System.out.printf("Discriminant: %.2f%n", D);
            System.out.println("Nature : No Real Roots");
        }
    }
}
