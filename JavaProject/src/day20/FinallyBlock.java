package day20;

public class FinallyBlock {

	public static void main(String[] args) {
		

		int num1=20;
		int num2=0;
		 
		try 
		{
		int result= num1/num2;
		System.out.println(result);
		}
		catch(Exception e)
		{
			System.out.println("handled the exception successfully");
		}
		finally
		{
			System.out.println("entered in to finally block");
		}
		
		System.out.println("statement 1.....");
		System.out.println("statement 2.....");
		System.out.println("statement 3.....");

		
	}

}
