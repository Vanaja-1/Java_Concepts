package day9Assignments;

public class RemoveSpaces {

	public static void main(String[] args) {
		// 8. Construct a program that removes all spaces from a given string.
		// Example: Given the input "he llo world", the output should be "helloworld".
		
		String str = "he llo world";
		
		String removedSpacefromStr=str.replace(" ", "");
		
		System.out.println(removedSpacefromStr);


	}

}
