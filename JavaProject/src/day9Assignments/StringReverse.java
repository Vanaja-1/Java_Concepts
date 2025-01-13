package day9Assignments;

import java.util.Arrays;

public class StringReverse {

	public static void main(String[] args) {
		
		//1. Write a program to reverse the order of characters in a given string.
		
		//Example: Given the input "hello", the output should be "olleh".
				//Method1:
				
				String s = "hello";
				System.out.println("length of the string:" + s.length());
				
				String rev= "";
				
				for(int i=s.length()-1;i>=0;i--)
				{
					rev=rev+s.charAt(i);
				}
				System.out.println("Reverse the String:"+ rev);
				
			//Method2:	
				
				StringBuffer sb = new StringBuffer("hello");
				
				String reverse_string =sb.reverse().toString();
				
				System.out.println("Reverse the String:"+ reverse_string);
				
			//Method3:	
				
						StringBuilder sb1 = new StringBuilder("hello");
						
						String reversestring1 =sb1.reverse().toString();
						
						System.out.println("Reverse the String:"+ reversestring1);
					
			//Method4:
				
				String str= "hello";
				
				String rev1 = "";
				
				char array[]=str.toCharArray();
				
				System.out.println(Arrays.toString(array));
				
				for(int i=array.length-1;i>=0;i--)
				{
					rev1=rev1+array[i];
				}
				System.out.println("Reverse the String:"+rev1);		
						
				
			}

		}
	
		
		
		
		
		
	


