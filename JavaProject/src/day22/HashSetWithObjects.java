package day22;

import java.util.HashSet;
import java.util.Iterator;

class Employee{
	
	
	int employeeno, salary;
	String name;
	
	Employee(int employeeno, int salary, String name)
	{
		this.employeeno=employeeno;
		this.salary=salary;
		this.name=name;
		
	}
}

public class HashSetWithObjects {
	
	public static void main(String[] args) {
		
		Employee emp1 = new Employee(1001,40000,"David");
		Employee emp2 = new Employee(1002,50000,"Daniel");
		Employee emp3 = new Employee(1003,60000,"Dan");
		
		HashSet<Employee> myset = new HashSet<Employee>();
		myset.add(emp1);
		myset.add(emp2);
		myset.add(emp3);
		/*
		//Read the data using for each loop
		
		for(Employee element:myset)
		{
			System.out.println(element.employeeno+" "+element.salary+" "+element.name);
		}
		*/
		//Read the data using for Iterator
		
		Iterator itr=myset.iterator();
		while(itr.hasNext())
		{
			Employee emp=(Employee) itr.next();
			System.out.println(emp.employeeno+" "+emp.salary+" "+emp.name);
		}
		
	}
	

}
