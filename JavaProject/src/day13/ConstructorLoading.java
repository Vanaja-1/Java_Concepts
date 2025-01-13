package day13;

public class ConstructorLoading {
	
	int a;
	int b;
	int c;
	
	double ap;
	double bq;
	double cr;
	ConstructorLoading(int a, int b)
	{
		this.a=a;
		this.b=b;
	}
	ConstructorLoading(int a, int b,int c)
	{
		this.a=a;
		this.b=b;
		this.c=c;
	}
	ConstructorLoading(double ap, double bq,double cr)
	{
		this.ap=ap;
		this.bq=bq;
		this.cr=cr;
		
	}
	int method()
	{
		return a+b+c;
	}
  double method1()
 {
	 return ap+bq+cr;
 }
	public static void main(String[] args) {
		
		ConstructorLoading cl1=new ConstructorLoading(10,20);
		ConstructorLoading cl2=new ConstructorLoading(10,20,30);
		ConstructorLoading cl3=new ConstructorLoading(10.5,20.5,30.5);
		 
		System.out.println(cl1.method());
		System.out.println(cl2.method());

		System.out.println(cl3.method1());
	}

}
