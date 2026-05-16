public class MethodException{
public static void checkeven(int a) throws Exception{
if(a%2==0)
{
 throw new Exception("odd is detected"+a);
}else{
System.out.println("it is even");
}
}
public static void main(String[]args){
try{
checkeven(4);
checkeven(7);
}
catch(Exception e){
System.out.println("exception caught:" + e);
}
finally{
System.out.println("program ends");
}
}
}