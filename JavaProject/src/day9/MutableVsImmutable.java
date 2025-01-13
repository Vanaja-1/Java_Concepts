package day9;

public class MutableVsImmutable {

	public static void main(String[] args) {
		
//	StringBuilder and StringBuffer are Mutable - we can change the original value of the object
		
		//StringBuilder
		
				StringBuilder sb = new StringBuilder("Hello");
				
				System.out.println("Before modification:"+sb); //Hello
				
				sb.append(" world");
				
				System.out.println("Before modification:"+sb); // Hello world
				
			//StringBuffer
				
				StringBuffer sb1 = new StringBuffer("Hello");
				
				System.out.println("Before modification:"+sb1); //Hello
				
				sb1.append(" world");
				
				System.out.println("Before modification:"+sb1); // Hello world
				
				
	//StringBuilder and StringBuffer are predefined classes in Java and have some methods.
				
				
	//StringBuilder	
				
				sb.append(" Java");
				
				System.out.println("Append:"+sb);
				sb.insert(11, " & ");
				System.out.println("Insert:"+sb);
				sb.replace(1, 2, "£");
				System.out.println("Replace:"+sb);
				sb.delete(11, 14);
				System.out.println("Delete:"+sb);
				sb.reverse();
				System.out.println("Reverse:"+sb);
	
						
				System.out.println("------------");
				
//String is Immutable - we can't change the original value of the object directly.

		String s = new String("hello");
		
		System.out.println("Before modification:"+s); //hello
		
		s.concat("world");
		
		System.out.println("After modification:"+ s); //hello
		
		
		
		
		
	}

}
