package day13;

public class MethodOverloading {
	
	int add;
	
	
	int cal(int a)
	{
		return a;
	}
	
	int cal(int a,int b)
	{
		return a+b;
	}
	int cal(int a, int b,int c)
	{
		return a+b+c;
	}

	
	
	public static void main(String[] args) {
		
		MethodOverloading ml= new MethodOverloading();
		
		
		System.out.println(ml.cal(10));
		System.out.println(ml.cal(10, 20));
		System.out.println(ml.cal(10, 20, 30));
		
	

	

		

	}

}
