import java.util.Scanner;
class Array3{
public static void main(String[]args){
Scanner obj = new Scanner(System.in);
System.out.println("enter the table you want");
int a = obj.nextInt();

for(int i =1;i<=10;i++){

System.out.println(i+"x"+ a +"="+ i*a);
}
}
}