package day5Assignment;

public class PalindromeCheckUsingDoWhileLoop {

	public static void main(String[] args) {
		

	//	4. Write a Java program to check if a given number is a palindrome using a do-while loop.
		
		
		int num=14241;
		
		int rev=0;
		
		int palindrome=num;
		
		do
		{
			//rev=rev*10+num%10;
			int digit=num%10;
			rev=rev*10;
			rev=rev+digit;
			num=num/10;
			
		}while(num>0);  //while(num!=0)
		
		
		
	if(palindrome==rev)
	{
		System.out.println(rev +" is a Palindrome number");
	}
	else
	{
		System.out.println(rev +" is not a Palindrome number");
	}
		
		
}

}
