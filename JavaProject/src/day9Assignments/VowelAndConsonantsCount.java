package day9Assignments;



public class VowelAndConsonantsCount {

	public static void main(String[] args) {
// 3. Develop a program that counts the number of vowels and consonants in a given string.
		
// Example: Given the input "hello", the program should return Vowels: 2, Consonants:3.
		
		String str = "hello";
		
		 int vowelcount=0;
		 int consonantcount=0;
		
		char ch[]=str.toCharArray();
		//System.out.println(Arrays.toString(ch));
		
		for(char c:ch)
		{
		 
		if(c=='a'|| c=='e'||c=='i'||c=='o'||c=='u')
		{
			vowelcount++;
			
		}
		else
		{
			consonantcount++;
		}
		
		}
		
		System.out.println(vowelcount);
		System.out.println(consonantcount);

	}

}
