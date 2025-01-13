package day9Assignments;

public class StringLength {

	public static void main(String[] args) {
// 4. Implement a program to calculate the length of a string without using the built-in length() method.
		
// Example: For the input "hello", the expected output is 5.
		
		
		String str="hello";
		
		char ch[]=str.toCharArray();
		
		int length=0;
		
		for(char c :ch)
		{
			System.out.println(c);
			
			length++;
		}
		System.out.println("length of the String: "+length);
	}
	

}
