package day20;

import java.util.Scanner;

public class ScannerDemo {

	public static void main(String[] args) {
	
		
		Scanner sc = new Scanner(System.in);
	
       /*  //String	
		 
		System.out.println("Enter name:");

		String name=sc.next(); //or String name = sc.nextLine();
		
		System.out.println("Name is : "+name);
		
		*/
		
		/*
		 
		//Character input
		System.out.println("Enter gender:");
		
		char gender=sc.next().charAt(0);
		System.out.println("Gender: "+ gender);
		
		*/
		
		//Numeric input
		System.out.println("Enter age:");
		int value=sc.nextInt();
		System.out.println("Age is: "+value);
		
		
		System.out.println("Enter price:");
		double price=sc.nextDouble();
		System.out.println("Price is :"+price);
		
		
		System.out.println("Enter mobile number: ");
		long mobile=sc.nextLong();
		System.out.println("mobile number is:"+mobile);
		

	}

}
