package day9Assignments;

import java.util.Arrays;

public class AnagramCheck {

	public static void main(String[] args) {
		// 9. Create a program to check if two strings are anagrams, meaning they contain the same characters but in a different order.
		
		// Example: For the inputs "listen" and "silent", the output should indicate true.

		
		String str1="listen";
		
		char arr1[]=str1.toCharArray();
		
	    Arrays.sort(arr1);
		
		//System.out.println(arr1);
		
		String str2="silent";
		
		char arr2[]=str2.toCharArray();
		
		Arrays.sort(arr2);
		
		//System.out.println(arr2);
		
		
		if(Arrays.equals(arr1, arr2))
		{
			System.out.println(str1 + " and " + str2 +" :are a anagrams");
		}
		else 
		{
			System.out.println(str1 + " and " + str2 +" :are not a anagrams");
		}
	}

}
