package day9Assignments;

import java.util.Arrays;

public class SplitString {

	public static void main(String[] args) {
// 10. Develop a program that splits a string into an array of substrings based on a specified delimiter.
		
// Example: Given the input "hello world", the output should be ["hello", "world"].
		
		String str ="hello world";
		
	String splitedstr[] = str.split(" ");
		
	System.out.println(splitedstr[0]);
	System.out.println(splitedstr[1]);
	
	System.out.println(Arrays.toString(splitedstr));
	}

}
