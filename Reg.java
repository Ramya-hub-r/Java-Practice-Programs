import java.util.Scanner;
import java.util.regex.*;
public class Reg{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String num = sc.next();
        String ptn = "^[a-zA-Z0-9].{7,}$";
        if(java.util.regex.Pattern.matches(ptn, num)){
            System.out.println("valid");
        }
        else{
            System.out.println("invalid");
        }
    }
}
