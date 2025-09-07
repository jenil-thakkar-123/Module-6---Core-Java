//Create a program to reverse a string and check for palindromes.
package core1;
import java.util.*;
public class P082{
public static void main(String []args){
Scanner sc=new Scanner(System.in);
String str=sc.nextLine();
if(Palindrome(str)){
System.out.println("string is palindrome");
}else{
System.out.println("string is not palindrome");
}
}
public static boolean Palindrome(String str){
int start=0;
int end=str.length()-1;
boolean b=false;
while(start<=end){
	if(str.charAt(start)==str.charAt(end) ){
	b=true;
	}else{
	return false;
	}
	start++;
	end--;
}
return b;
}

}
