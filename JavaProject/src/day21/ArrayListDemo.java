package day21;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
		

	//	ArrayList list= new ArrayList();  //Generic
		
		List mylist= new ArrayList();  //Generic
		
	//ArrayList<String> mylist = new ArrayList<String>(); //Without Generic
		
		mylist.add(100);
		mylist.add(10.5);
		mylist.add("Welcome");
		mylist.add(100);
		mylist.add('A');
		mylist.add(true);
		mylist.add(null);
		mylist.add(null);
		
		
		//Finding the size of ArrayList
		System.out.println(mylist.size());
		
		//Printing the ArrayList elements
		System.out.println(mylist);
		
		//Remove the element from ArrayList
		System.out.println(mylist);
		mylist.remove(3);
		System.out.println(mylist);
		
		//Inserting an element on existing index
		System.out.println(mylist);
		mylist.add(2, "Java");
		System.out.println(mylist);  //move the indexes to next index
		
		//Modification
		System.out.println(mylist);
		mylist.set(2, "Python");
		System.out.println(mylist); 
		
		
		//Access specific element
		System.out.println(mylist.get(3));
		
		
		//Read the elements from normal for loop
		for(int i=0;i<mylist.size();i++)
		{
			System.out.println(mylist.get(i));
		}
		System.out.println("--------------");
		//Read the elements from for each loop
		
		for(Object list:mylist)
		{
			System.out.println(list);
		}
		System.out.println("--------------"); 
		//Read the elements from iterator
		
		Iterator itr=mylist.iterator();
		
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		
		//Removing the specific elements from ArrayList
		
		ArrayList mylist1 = new ArrayList();
		mylist1.add(100);
		mylist1.add("Java");
		
		System.out.println(mylist);
		mylist.removeAll(mylist1);
		System.out.println(mylist);
		
		//Clear all the elements from ArrayList
		
		mylist.clear();
		System.out.println(mylist);
	}

}
