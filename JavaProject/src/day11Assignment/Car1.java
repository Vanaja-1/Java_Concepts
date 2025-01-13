package day11Assignment;

public class Car1 {

	/*
	 Assignment 2: Constructor Implementation
	• Objective: Learn how to use constructors to initialize objects.
	• Task:
	o Modify the Car class to include a constructor that initializes the attributes make,
	model, and year.
	o Create an object using the constructor and display the car’s details using the
	displayInfo() method.
	 */
	
	String make; 
	String model;
	 int year ;
	 
	 //method
	 Car1(String carmake,String carmodel,int caryear)
	 
	 {
		make=carmake;
		model=carmodel;
		caryear=year;
		
	 }
	 
	 void display()
	 {
		 System.out.println("Car make :" + make);
		 System.out.println("Car model :" + model);
		 System.out.println("Car year :" + year);
	 }


public static void main(String[] args) {
		
Car1 car=new Car1("Audi","A3",2024);

car.display();

	}

}
