package day22;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetDemo {

	public static void main(String[] args) {
		
		
	     //Set set =new HashSet(); //generic
		//Set<String> set =new HashSet<String>(); //specific to string
		
		HashSet set =new HashSet();
	     
	      //Adding the elements to HashSet
	      set.add(100);
	      set.add(100); //duplicate is not allowed 
	      set.add(10.5);
	      set.add("Welcome");
	      set.add('A');
	      set.add(true);
	      set.add(null); // only single null is allowed
	      set.add(null); 
	      
	    //Size of the HashSet
		  System.out.println("Size of the Array:"+set.size());  //6
	      
	    //printing - insertion order not preserved
	      System.out.println("Element in hashset:" +set); //[null, A, 100, 10.5, Welcome, true
	     
	     //Remove the element
	     System.out.println("Before remove the element:"+set);
	     set.remove(10.5);
	     System.out.println("After remove the element:"+set); //[null, A, 100, Welcome, true]
	     
	     //Insertion  
	     System.out.println("Before add the element:"+set);
	     Set set1 = new HashSet();
	     set1.add(23);
	     set1.add("java");
	     
	     set.addAll(set1);
	     
	     System.out.println("After add the element:"+set); //[null, A, java, 100, 23, Welcome, true]

	     
	     //Access the specific element - is not possible, index is not supported
	     
	    
	     //We can access specific element in different way.
	     
	     ArrayList list = new ArrayList(set);
	     System.out.println("Elements in the ArrayList:"+list); //[null, A, java, 100, 23, Welcome, true]
	     System.out.println("Element in the 4th index is:"+ list.get(4)); //23
	     
	   //converting back to Set
	     
	     Set set2 = new HashSet(list);
	     System.out.println(set2);
	     
	     //Read the elements using for...each loop 
	     System.out.println("Read the elements with for each loop:");
	     for (Object element:set)
	     {
	    	 System.out.println(element);
	    	 
	     }

	   //Read the elements using Iterator
	     System.out.println("Read the elements with Iterator:");
	     
	  Iterator itr=  set.iterator();
	  while(itr.hasNext())
	  {
		  System.out.println(itr.next());
	  }
	     
	
	//Checking if HasgSet is empty.
	  System.out.println("Is HashSet empty:"+set.isEmpty());
	  
	//Clearing
	  set.clear();
	  System.out.println("After clearing the set:"+set);
	  
	//Checking if HasgSet is empty.
	  System.out.println("Is HashSet empty:"+set.isEmpty());
	}

}
