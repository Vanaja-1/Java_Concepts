package day11Assignment;

public class Car {
	
	/*
	 Assignment 1: Basic Class and Object Creation
• Objective: Create a simple class with attributes and methods.
• Task:
o Define a class named Car with attributes: make, model, and year.
o Create a method displayInfo() that prints the details of the car.
o In the main method, create an object of the Car class, set values for the attributes,
and call the displayInfo() method to display the car’s details.
	 */
	//Attributes
String make; 
String model;
 int year ;
 
 //method
 void displayInfo()
 {
	 
	 System.out.println("Car make :" + make);
	 System.out.println("Car model :" + model);
	 System.out.println("Car year :" + year);
 }
	

	public static void main(String[] args) {
		
		Car carobject = new Car();
		
		carobject.make= "BWM";
		carobject.model= "IX3";
		carobject.year=2022;
		
		carobject.displayInfo();
	}

}
