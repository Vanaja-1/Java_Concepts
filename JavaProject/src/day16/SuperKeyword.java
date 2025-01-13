package day16;

/*class parent
{
	  int num=20;
	  
	  void display()
	  {
		  System.out.println("dispay method from parent class...");
	  }
	  
	  //constructor
	  
	  parent()
	  {
		  System.out.println("Cosnstructor calling from parent class...");
	  }
}

class child
{
	
	int num =40; //overridden
	
	void show()
	{
		System.out.println(num);
	//super.num;
	
	}
	void display() //overridden
	  {
		  //System.out.println("dispay method from child class...");
	
	  }
	  
	  //constructor
	  
	 child()
	  {
		 // System.out.println("Cosnstructor calling from child class...");
		 super();
	  }
}


public class SuperKeyword {

	public static void main(String[] args) {
		
		child ch =new child();
	  //  ch.display();
	    ch.show();
		//child ch =new child();
		

	}

}*/


class Parent
{
	int num=10;
	
	void display()
	{
		System.out.println("This is display() method from Parent class...");
	}
	
	Parent()
	{
		System.out.println("Parent class constructor..");
	}

}

class Child extends Parent
{
	int num=20;   //overridden
	
	void show()
	{
		//System.out.println(num);
		System.out.println(super.num);
	}
	
	void display()
	{
		//System.out.println("This is display() method from Child class...");
		super.display();
	}
	
	Child()
	{
		//System.out.println("Child class constructor...");
		super(); // this will call parent class constructor
	}
	
}



public class SuperKeyword {

	public static void main(String[] args) {
	
		/*Child ch=new Child();
		ch.show();
		
		ch.display();
		*/
		
		Child ch=new Child();
		ch.display();
	}

}
