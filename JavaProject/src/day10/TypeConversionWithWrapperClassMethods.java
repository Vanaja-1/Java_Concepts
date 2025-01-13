package day10;

public class TypeConversionWithWrapperClassMethods {

	public static void main(String[] args) {
		
//1)   String ----> int, double, boolean, char   (using Wrapper class methods)
		
		// String ----> int
		String s1 ="10";
		String s2 ="20";
		
		System.out.println(s1+s2); //1020
		
		int sum=Integer.parseInt(s1)+Integer.parseInt(s2); 
		
		System.out.println(sum); //30
		// String ----> double
		String s3 ="10.5";
		String s4 ="20.5";
		
		System.out.println(s3+s4); //10.520.5
		
	    double sum1=Double.parseDouble(s3)+Double.parseDouble(s4); 
		
		System.out.println(sum1); //31.0
		
		// String ----> boolean
		String s5 ="true";
		
		System.out.println(s5); //true
		
	    boolean sum2=Boolean.parseBoolean(s5); 
		System.out.println(sum2 ); //true
		
		//String-->char, in char changing from String->char is not applicable parseChar so use the CharAt();
		
		String s6="A";
		
		System.out.println(s6); //A
		 
		char ch=s6.charAt(0);
		
		System.out.println(ch); //A
		
		System.out.println("---------------");
		
		//2) int,double,boolean,char ------>String
				// valueOf()
				
				
				//int--->String
				int x=100;
				String str=String.valueOf(x);
				System.out.println(str); //100   here 100 is in string format
				
				//double -->String
				double d=10.5;
				String str1=String.valueOf(d);
				System.out.println(str1); //10.5
			
				
				//boolean-->String
				boolean b=true;
				String str3=String.valueOf(b);
				System.out.println(str3); //true
				
				//char-->String
				
				char c='A';
				String str4=String.valueOf(c);
				System.out.println(str4); //A
				
				//Is there a way to check how many objects are created in each class?
				//In arrays,how can we access the method of array without creating class of Array?
		
				
	}

}
