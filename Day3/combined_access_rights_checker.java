package Bridge_lab.Day3;
import java.util.Scanner;
public class combined_access_rights_checker {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the code");
        int code=sc.nextInt();
        boolean view=false;
        boolean edit=false;
        boolean delete=false;
        if(code ==1 || code==3 || code==5){
            view=true;
        }
        if(code ==2 || code ==3 || code==6){
            edit=true;
        }
        if(code==4 || code==5 || code==6){
            delete=true;
        }
        System.out.println("Code " + code + " -> View: " 
            + (view ? "Yes" : "No") + " | Edit: " 
            + (edit ? "Yes" : "No") + " | Delete: " 
            + (delete ? "Yes" : "No"));
    }
}
