package day21;

import java.util.ArrayList;
import java.util.Iterator;

class Student
{
	
	int rollno,age;
	String name;
	
	Student(int rollno,int age, String name)
	{
		this.rollno=rollno;
		this.age=age;
		this.name= name;
}

}
public class ArrayListWithObjects {

	public static void main(String[] args) {
		

		Student stu1= new Student(101,10,"John");
		Student stu2= new Student(102,12,"Paul");
		Student stu3= new Student(103,13,"Smith");
		
	//ArrayList<Object> mylist =new ArrayList<Object>();
	ArrayList<Student> mylist =new ArrayList<Student>();
	
	mylist.add(stu1);
	mylist.add(stu2);
	mylist.add(stu3);
/*	
	//Read the elements using Iterator
	Iterator itr=mylist.iterator();
	
	while(itr.hasNext())
	{
		Student st=(Student) itr.next();
		System.out.println(st.rollno+" "+st.age+" "+st.name);
	}
	
	System.out.println("----------------");
	*/
	//Read the elements using for each loop
	for(Student list:mylist)
	{
	
		System.out.println(list.age+"  "+list.rollno+"  "+list.name);
	}
	
	
	
	
	}

}
