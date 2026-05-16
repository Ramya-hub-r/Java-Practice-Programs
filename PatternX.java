import java.util.Scanner;
class PatternX{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sc.nextInt();
        int c = 1;
        for(int i = 0; i<n ; i++){
            for(int j =0 ; j<n ; j++){
               System.out.print(c + " ");
               c= c+1;
                }
                System.out.println();
            }
            
        }
    }
