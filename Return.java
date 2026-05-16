public class Return{
int sum(int a, int b){
int c = a+b;
return c;
}
public static void main(String[] args){
Return obj = new Return();
int ans = obj.sum(20,10);
System.out.println("sum is:"+ ans);
}
}
