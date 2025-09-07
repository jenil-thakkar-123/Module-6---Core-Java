//Write a program to perform matrix addition and subtraction using 2D arrays
package core1;
import java.util.*;
class P081{
public static void main(String []args){
int[][] arr1={ 
	{1,2,3},
	{3,5,6} };
int[][] arr2={ {2,4,6},{2,3,5} };
add(arr1,arr2);
sub(arr1,arr2);
}
public static void add(int[][] arr1,int[][] arr2){
int[][] ans=new int[3][3];
for(int i=0;i<arr1.length;i++){
	for(int j=0;j<arr1[i].length;j++){
	ans[i][j]=arr1[i][j]+arr2[i][j];
	}
}
System.out.println("Addition of matrix : "+Arrays.deepToString(ans));
}
public static void sub(int[][] arr1,int[][] arr2){
int[][] ans=new int[3][3];
for(int i=0;i<arr1.length;i++){
	for(int j=0;j<arr1[i].length;j++){
	ans[i][j]=arr1[i][j]-arr2[i][j];
	}
}
System.out.println("subtraction of matrix : "+Arrays.deepToString(ans));
}
}
