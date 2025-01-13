package day7;

import java.util.Arrays;

public class ObjectTypeArray {

	public static void main(String[] args) {
		

		//toString()
			int[] numbers = {1, 2, 3, 4, 5};
			System.out.println("Array: " + Arrays.toString(numbers));
		//sort()
			int[] numbers1 = {5, 3, 1, 4, 2};
			Arrays.sort(numbers1);
			System.out.println("Sorted Array: " + Arrays.toString(numbers1));
         //Parallel sort
			int[] numbers2 = {5, 3, 1, 4, 2};
			Arrays.parallelSort(numbers2);
			System.out.println("Parallel Sorted Array: " + Arrays.toString(numbers2));
        //Binary sort
			int[] numbers3 = {7, 8, 9, 10, 11};
			int index = Arrays.binarySearch(numbers3, 9);
			System.out.println("Element found at index: " + index);
	
	
	String s = "Welcome";
	System.out.println("Returns the index value at 2:"+ s.charAt(2));
	
	char array[]=s.toCharArray();
	System.out.println(Arrays.toString(array));
	
	String s1 = "Welcome";
	String s2 = new String("Welcome");
	
	
	if(s1.equals(s2))
	{
		System.out.println("true");
	}
	else 
	{
		System.out.println("false");
	}
	
	int n1=10;
	int n2=20;
	
	if(n1==n2)
	{
		System.out.println("true");
	}
	else
	{
		System.out.println("false");
	}
	
	}

}
