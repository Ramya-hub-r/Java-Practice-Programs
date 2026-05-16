import java.util.*;
public class ArrayList{
public static void main(String[] args){
ArrayList <Integer> list = new ArrayList<>();
list.add(0);
list.add(11);
list.add(5);
list.add(9);
list.add(18);
list.add(12);
int max = list.get(0);
for(int i = 0; i<= list.size(); i++){
if(list.get(i)>max){
max = list.get(i);
}
}
System.out.println(max);
}
}