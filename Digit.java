import java.util.*;
class Digit{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int sum = 0;
        int sum1 =0;
        int temp = num;
        int count = 0;
        int count1 = 0;
        while(temp>0){
            int digit = temp%10;
            sum = sum + digit;
            temp =temp/10;
            if(digit % 2== 0){
                count++;
            }else{
                count1++;
            }
            int fact = 1;
            int total =0;
            for(int i = 1; i<=digit;i++){
                fact = fact*i;
            }
          total = total+fact;
            
            }
            int box = sum;
            while(box>0){
                int digit1 = box%10;
                sum1 = sum1 +digit1;
                box/=10;
            }
            System.out.println("the digit is: "+ num);
            System.out.println("the sum of digit is: "+ sum);
            System.out.println("no of even digit is: "+ count);
            System.out.println("no of odd digit is: "+ count1);
            System.out.println("numeralogy is: "+ sum1);
            System.out.println("factorial of digit is: "+ num);

            
        }
    }
