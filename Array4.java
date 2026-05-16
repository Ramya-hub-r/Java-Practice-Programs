import java.util.Scanner;
class Array4{
public static void main(String[]args){
Scanner obj = new Scanner(System.in);
System.out.println("enter the array size:");
int size= obj.nextInt();
int[] arr = new int[size];
for(int i =0;i<size;i++){
arr[i] = obj.nextInt();
}
if(size%2==0){
System.out.println("THE middle element is:");
System.out.println(arr[(size/2)-1]);

System.out.println(arr[(size/2)]);

}else{
System.out.println("the middle element is:");
System.out.println(arr[(size-1/2)]);
}
}
}
