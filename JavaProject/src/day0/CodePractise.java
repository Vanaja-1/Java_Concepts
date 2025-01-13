package day0;

import java.util.ArrayList;
import java.util.Arrays;

public class CodePractise {

	public static void main(String[] args) {
		
		//static int a=20; 
		//int b= a + 10; 
		//System.out.println(b); 

		ArrayList<Integer> a = new ArrayList<>();
		a.add(1);
		a.add(2);
		a.add(3);
		a.add(4); // Corrected line
		a.removeAll(new ArrayList<>(Arrays.asList(1, 3, 4, 5)));
		System.out.println(a);
		
		
		
			
	}

}
