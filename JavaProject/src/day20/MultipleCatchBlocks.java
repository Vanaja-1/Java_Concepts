package day20;

public class MultipleCatchBlocks {

	public static void main(String[] args) {
		
	//Example 1
	/*
		try
		{
		int a[]= new int[4];
		//a[2]=20;
		System.out.println(a[7]);
		
		int result=100/2;
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Handled with ArrayIndexOutOfBoundsException");
		}
		catch(ArithmeticException e) 
		{
			System.out.println("Handled with ArithmeticException");
		}
*/
		
//Example 2
		
		try
		{
		int a[]=new int [3];
		System.out.println(a[4]);
		}
		catch(Exception e)
		{
			System.out.println("Handled exception");
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		}
	}


