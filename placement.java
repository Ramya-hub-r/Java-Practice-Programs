// largest element in array
/*import java.util.*;
class LargestArray{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int[] arr = new int[num];
        for(int i = 0; i<num;i++){
            arr[i]= sc.nextInt();
        }
        int max = arr[0];
        for(int i = 1; i<num ; i++){
            if(arr[i]>max){
                max = arr[i];
            }
           
        } 
    }System.out.print("maximum no is:"+max);
}
*/





// SECOND LARGEST ELEENT IN ARRAY
import.java.uti.*;
class SecondArray{
    public static void main(String){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int[] arr = new int[num];
        for(int i = 0;i<num; i++){
            arr[i]= sc.nextInt();
        }
        int max = Integer.MIN_VALUE;
        int second =  Integer.MIN_VALUE;
        for(int = 1; i<num ; i++)
        {
            if(arr[i]>max){
                second = max;
                max = arr[i];
            }
            else if (arr[i]>second && arr[i]!= max){
                second = arr[i];

            }
        }
    if(second == Intger.MIN_VALUE){
        System.out.println("there is no second no:");
    
    }
    else{
        System.out.println("second lagest no is:"+second);
    }
    }
}