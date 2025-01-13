package day14;

public class StaticDemo {
	
	static int a=20; //static variable
	 int b=30;       //Non-static variable
	 
	static void m1() //static method
	 {
		System.out.println("m1 is Static method");
	 }
	void m2() //Non-static method
	{
		System.out.println("m2 is Non-static method");
	}
	
	void m3() //3. Non-static method can access everything directly
	{
		System.out.println(a);
		System.out.println(b);
		
		m1();
		m2();
	}
	
	
	
	/*
	 * public static void main(String[] args)
	{ 
//Static variable and methods can call without creating an object
	//1. Static Methods Can Access Static Stuff Directly:
	
		System.out.println(a);
		
// Non-Static variable and methods can't call without creating an object, should create an object
		
//2. Static Methods Can Access Non-Static Stuff Through an Object:	
		StaticDemo sd= new StaticDemo();
		System.out.println(sd.b);
	
	}*/
	
	

}
