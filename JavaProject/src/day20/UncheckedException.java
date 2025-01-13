package day20;

import java.util.Scanner;

public class UncheckedException {

	public static void main(String[] args) {
		
	//Example 1	: ArithmeticException
		Scanner sc= new Scanner(System.in);
		
	/*	 System.out.println("Enter number: ");
		int num= sc.nextInt();

		 try
		 {
			 System.out.println(num/0);
		 }
		 catch(ArithmeticException e)
		 {
			 System.out.println("Invalid input");
		 }
	*/
		
		
//Example 2: NumberFormatException
		
		
	/*		
		System.out.println("Enter a string: ");
		 String s=sc.next();
		
		try
		{
			int num= Integer.parseInt(s);
			System.out.println(num);
		}
		catch(NumberFormatException e)
		{
			System.out.println("Invalid input");
		}
	*/
		
	/*	
	 
//Example 3: NullPointerException
		String s =null;
		//String s1 ="";
		try
		{	
		System.out.println(s.length());
		}
		catch(NullPointerException e)
		{
			System.out.println("Invalid input");
		}
	*/	
		
//Example 4: ArrayIndexOutOfBoundsException
	
		int a[] = {10,20,30,40,50};
		try 
		{
		System.out.println(a[5]);
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Invalid Array index");
		}
		System.out.println("Program is executing...");
		System.out.println("Program is finished...");
		
		
	}
	

}
