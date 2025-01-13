package day16;

class Employee
{
	String empname;
	double Salary()
	{
		return 0;
	}
}
class fulltimeEmployee extends Employee
{
	@Override 
	double Salary()
	{
		return 20000;
	}
}
class parttimeEmployee extends Employee
{
	@Override 
	double Salary()
	{
		return 50000;	
			
	}
}

public class MethodOverridePossibleWithInheritance {

	public static void main(String[] args) {
		
	/*	Employee emp= new Employee();  //called from parent class Employee
		System.out.println(emp.empname="Yash");
		System.out.println(emp.Salary());
		
		fulltimeEmployee ftm = new fulltimeEmployee(); //called from child class fulltimeEmployee
		System.out.println(emp.empname="Paul");
		System.out.println(ftm.Salary());
		
		parttimeEmployee ptm= new parttimeEmployee(); //called from child class parttimeEmployee
		System.out.println(ptm.empname="Peter");
		System.out.println(ptm.Salary());
	*/	
		//Run time polymorphism
		
		Employee emp1= new fulltimeEmployee(); //called from child class fulltimeEmployee
		System.out.println(emp1.empname="wah");
		System.out.println(emp1.Salary());
		
	    Employee emp2= new parttimeEmployee(); //called from child class parttimeEmployee
	    System.out.println(emp2.empname="Louise");
	    System.out.println(emp2.Salary());


	}

}
