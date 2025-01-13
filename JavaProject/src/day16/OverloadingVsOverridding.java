package day16;

//overload
class ABC
{
	void m1(int a)
	{
		System.out.println(a); 
	}
	void m2(int b)
	{
		System.out.println(b);
	}
}
class XYZ extends ABC
{
	
	void m1(int a) //Overriding
	{
		System.out.println(a*a); 
	}
	void m2(int b)  //Overriding
	{
		System.out.println(b*b);  
	} 
	void m3(int a , int b)  //Overloaded
	{
		System.out.println(a+b); 
	}
}


public class OverloadingVsOverridding {

	public static void main(String[] args) {
		
		XYZ xyzobj= new XYZ();
		
		xyzobj.m1(10);  //called from m1 method from XYZ child class
		xyzobj.m2(20);  //called from m2 method from XYZ child class
		xyzobj.m3(10,20); //called from m3 method from XYZ child class
	
		
		
		ABC abcobj = new ABC();
		abcobj.m1(5);  //called from m1 method from ABC parent class
		abcobj.m2(9);  //called from m2 method from ABC parent class
		
		
		
	}

}
