package day9Assignments;

public class PalindromeCheck {

	public static void main(String[] args) {
		
	//	2. Create a program to check if a given string is a palindrome (a word that reads the same forwards and backwards).
				
	// Example: For the input "madam", the output should indicate true.
		
		String st = "madam";
		
		String rev="";
	
		
	for(int i=st.length()-1;i>=0;i--)
	{
		rev =rev+st.charAt(i);
	}
	System.out.println(rev);
		 
	if(st.equals(rev))
	{
		System.out.println(rev + " : is a Palindrome");
	}
	else
	{
		System.out.println(rev + " : is not a Palindrome");	
	}
		
		
		

	}

}
