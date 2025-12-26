package Exceptionhandling;

import java.util.Scanner;

public class Student {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
	     try {
	    	 System.out.println("Enter name of the user:");
	    	 String s=sc.next();
	    	 System.out.println("Enter the index number:");
	    	 int n=sc.nextInt();
	    	 char c=s.charAt(5);
	    	 System.out.println("character at index"+n+": "+c);
	     }
	     catch(StringIndexOutOfBoundsException e) {
	    	 System.out.println("Error! index out of boundry");
	     }
	     catch(Exception a) {
	    	 System.out.println("Invalid input");
	     }
	     finally {
	    	 System.out.println("Program completed");
	     }
	    	 
	     }
}