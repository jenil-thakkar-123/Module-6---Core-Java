//Implement a simple menu-driven program using a switch-case
	 package core1;

	 public class P032 {
	     public static void main(String[] args) {
	         System.out.println("1.Car  2.Bike  3.Bus");

	         int c = 2; 
	         switch (c) {
	             case 1:
	                 System.out.println("You selected Car");
	                 break;
	             case 2:
	                 System.out.println("You selected Bike");
	                 break;
	             case 3:
	                 System.out.println("You selected Bus");
	                 break;
	             default:
	                 System.out.println("Invalid input");
	         }
	     }
	 }
