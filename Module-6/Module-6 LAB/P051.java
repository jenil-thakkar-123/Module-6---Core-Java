//Write a program to find the maximum of three numbers using a method.
package core1;
import java.util.*;

public class P051{
public static void main(String []args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter three numbers: ");
System.out.print("value X : ");
int x =sc.nextInt();
System.out.print("value Y : ");
int y=sc.nextInt();
System.out.print("value Z : ");
int z=sc.nextInt();
findMax(x,y,z);
}
public static void findMax(int x,int y,int z){
if(x>=y && y>=z){
System.out.println("X is Max");
}else if(y>=z && x>=z){
System.out.println("Y  is Max");
}else if(z>=y && y>=x){
System.out.println("Z is Max");
}else{
 System.out.println("error");
}
}
}
