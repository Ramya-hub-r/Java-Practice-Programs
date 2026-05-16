public class ExceptionExample{
public static void main(String[]args)
{
try{
int a = 10/0;
System.out.println("answer is:"+a);
}
catch(ArithmeticException e){
System.out.println("caught exception"+e);
}
finally{
System.out.println("program executed");
}
}
}
