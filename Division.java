package Exceptionhandling;

import java.util.Scanner;

public class Division {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		try
		{
		System.out.println("Enter num1:");
		int n1=sc.nextInt();
		System.out.println("Enter num2:");
		int n2=sc.nextInt();
		int div=n1%n2;
		System.out.println(div);
		}
		catch(ArithmeticException e) {
			System.out.println("Error:cannot divide by zero");
		}
		
		catch(Exception a) {
			System.out.println("Arithmetic Exception");
		}
		finally {
			System.out.println("program completed");
		}
		

	}

}
