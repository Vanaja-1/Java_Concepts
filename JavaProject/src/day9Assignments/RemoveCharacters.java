package day9Assignments;

public class RemoveCharacters {

	public static void main(String[] args) {
		// 11. Write a program to remove every occurrence of a specified character from a given string.
		// Example: For the input "hello" and removing 'l', the output should be "heo".
       
		
		String str="hello";
		
	    String removedStr=	str.replace("l", "");
	
		 System.out.println("Removed String: "+ removedStr);

	}

}
