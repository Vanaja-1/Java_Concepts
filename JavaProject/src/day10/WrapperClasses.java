package day10;

import java.util.ArrayList;

public class WrapperClasses {

	public static void main(String[] args) {
		
// 1. Converting primitive data to object type (Auto Boxing)
		
		int i=10;
		double d=10.5;
		boolean b= true;
		char c='A';
		
		
		//Integer iobj=new Integer(i); //deprecated//obsolete
		
		Integer iobj =i;
		System.out.println(iobj);
		Double dobj=d;
		System.out.println(dobj);
		Boolean bobj =b;
		System.out.println(bobj);
		Character cobj = c;
		System.out.println(cobj);
		System.out.println("--------------");
// 2.	Converting object type data to primitive (Un boxing): 	
		
		int intvalue = iobj;
		double doublevalue =dobj;
		char charvalue=cobj;
		boolean boolvalue= bobj;
		
		
		System.out.println(intvalue);
		System.out.println(doublevalue);
		System.out.println(charvalue);
		System.out.println(boolvalue);
		
//3. storing null
		
		//int x =null; //not allowed
		Integer x =null;  //allowed
		
		System.out.println(x);
		
//4. Collections allowed only wrapper classes
		
	//	ArrayList<int> arr= new ArrayList(); //not allowed
		ArrayList<Integer> array= new ArrayList();  //allowed
		System.out.println(array);
		
 //5. Data conversion using wrapper class methods...
		   //another example....
	}

}
