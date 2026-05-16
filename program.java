import java.util.Scanner;
class  Program{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the array size");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
           arr[i]= sc.nextInt();
           System.out.println(arr[i]);
        }
        System.out.println("enter target value");
        int target = sc.nextInt();
        for(int i = 0; i< n; i++){
            for(int j = 1;j<n ; j++){
                if(arr[i]+arr[j]== target){
                    System.out.println(arr[i] + "" + arr[j]);
                    return;
                }
            }
        }


    }
}