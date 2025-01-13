package day15;

//parent
class vehicle
{
	String brand = "BWM";
	
	void start()
	{
		System.out.println("Vehicle is starting....");
	}

	public char[] brand() {
		// TODO Auto-generated method stub
		return null;
	}
}
//child
class car extends vehicle
{
	String model="x2";
	
	void display()
	{
		System.out.println(brand);
		System.out.println(model);
	}
	
}


public class SingleInheritance {
	
	public static void main(String[] args) {
		
//parent
	vehicle vehicle = new vehicle();
	System.out.println(vehicle.brand);
	vehicle.start();
		
//child
	car car = new car();
	System.out.println(car.brand);
	System.out.println(car.model);
	car.start();
	car.display();
				
//parent class holds child class //up casting is possible 
	vehicle vehicle1 = new car();
    vehicle1.start();
    
 /*   
//child class holds parent class
    car c= (car) new vehicle(); //down casting is not possible, throwing run time an error
  System.out.println((c.brand)); //exception
  System.out.println((c.model));
  c.start();
  c.display();
  
  */
    
    
    
	}

}
