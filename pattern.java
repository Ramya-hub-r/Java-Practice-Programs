import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int c = sc.nextInt();
        int a =0;
        int b= 1;
        for(int i= 1;i<=c;i++){
            for(int j = 1;j<=i;j++){
                System.out.print(b+" ");
                int next = a+b;
                a = b;
             b = next;
              
            }
            System.out.println();
        }
    }
}