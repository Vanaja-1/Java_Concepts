package day11Assignment;

public class Student {
	
	
	/*
	 * Assignment 3: Multiple Objects
• Objective: Practice creating and managing multiple objects.
• Task:
o Create a class Student with attributes: name, rollNumber, and grade.
o Implement a method displayStudentInfo() to print student details.
o In the main method, create three Student objects with different details and call the
displayStudentInfo() method for each object.
	 */
	
	
	//Attributes
	
	String name;
	int rollNumber;
	char grade;
	
	//Method
	void displayStudentInfo()
	{
		 System.out.println("Student name :" + name);
		 System.out.println("Student rollNumber :" + rollNumber);
		 System.out.println("Student garde :" + grade);
	}
	
	

	public static void main(String[] args) {
		
Student student1 = new Student();
student1.name ="John";
student1.rollNumber=100;
student1.grade='A';
student1.displayStudentInfo();

System.out.println("------------------");

Student student2 = new Student();
student2.name ="Paul";
student2.rollNumber=101;
student2.grade='B';
student2.displayStudentInfo();

System.out.println("----------------");

Student student3 = new Student();
student3.name ="Louise";
student3.rollNumber=103;
student3.grade='A';
student3.displayStudentInfo();


		
	}

}
