package day14;

public class StaticMain {

	public static void main(String[] args)
	{ 
		
	// Static variables and methods can belongs to the class itself, rather than any instance
	// so instead of calling an object, we can call class name.
		
		System.out.println(StaticDemo.a);
		StaticDemo.m1(); 
		
		
		
		
// Non-Static variable and methods can't call without creating an object, should create an object
		
//2. Static Methods Can Access Non-Static Stuff Through an Object:	
		StaticDemo sd= new StaticDemo();
		System.out.println(sd.b);
	
	      sd.m2();
	      System.out.println("----------------");
	      sd.m3();   
	      
		
		
	}
	
}
