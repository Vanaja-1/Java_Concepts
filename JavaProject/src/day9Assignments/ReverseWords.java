package day9Assignments;

public class ReverseWords {

	public static void main(String[] args) {
		// 13. Create a program that reverses the order of words in a given sentence.
		
		// Example: For the input "hello world", the output should be "world hello".
		
		
	    String str= "hello world";
		
		String splitedString []= str.split(" ");
		
		System.out.println(splitedString[0]);
		String ss1 =splitedString[0];
		
		
		System.out.println(splitedString[1]);
		String ss2=splitedString[1];
		
		StringBuilder sb = new StringBuilder(ss2);
		
		String revwords= sb.append(" ").append(ss1).toString();
		
		System.out.println("Reverse Words: "+ revwords);
		
		
	
	}
}