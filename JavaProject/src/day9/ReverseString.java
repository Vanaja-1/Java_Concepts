package day9;

import java.util.Arrays;

public class ReverseString {

	public static void main(String[] args) {
		
// Length and charAt()
	//case1	
		
	/*	String s = new String("hello");
		
		String rev="";
		
		for(int i=s.length()-1;i>=0;i--)
		{
		  rev =rev+s.charAt(i);
		}
		
		System.out.println(rev);
		*/
		
	//case2
		String s = new String("hello");
		String rev ="";
		char a[]=s.toCharArray();
		System.out.println(Arrays.toString(a));
		
		for(int i=a.length-1;i>=0;i--)
		{
			rev=rev+a[i];
		}
		System.out.println(rev);
		
	//case3
		
		
		String s1 = new String("welcome");
		StringBuilder sb= new StringBuilder(s1);
		String rev1=sb.reverse().toString();
		System.out.println(rev1);
		System.out.println("Reverse string in string format:"+ rev1);
	}
	
	
	

}
