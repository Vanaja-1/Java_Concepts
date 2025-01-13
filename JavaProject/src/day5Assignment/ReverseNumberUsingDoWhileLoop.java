package day5Assignment;

public class ReverseNumberUsingDoWhileLoop {

	public static void main(String[] args) {
		//  do while loop
//3. Write a Java program to reverse a given number using a do-while loop.
		
		int num=1234;
		
		int rev=0;
		
		do
		{
			//System.out.println(rev);
			rev=rev*10+num%10;
			num=num/10;
		}
		while(num!=0);
		
		System.out.println(rev);
		
	}

}
