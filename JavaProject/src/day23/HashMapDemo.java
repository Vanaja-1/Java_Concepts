package day23;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class HashMapDemo {

	public static void main(String[] args) {
		

		//HashMap hm1= new HashMap();
		
		//Map<Integer,String> hm2= new HashMap<Integer,String>();
		
		
		HashMap<Integer,String> hm= new HashMap<Integer,String>();
		
		//Adding pairs to HashMap
		
		hm.put(101, "Smith");
		hm.put(102, "Smir");
		hm.put(103, "John");
		hm.put(102, "Scott");
		hm.put(104, "Mary");
		hm.put(105, null);
		hm.put(null, null);
		hm.put(null, "Paul");
		
		//Size of HashMap
		System.out.println("Size of HashMap:"+ hm.size());
		
		//Printing the HashMap
		System.out.println("HashMap contains:"+ hm);

		
		//Remove the HashMap
		System.out.println("Before remove HashMap contains:"+ hm);
		System.out.println("Remove one pair from HashMap:" + hm.remove(104));
		System.out.println("After remove HashMap contains:"+ hm);

		//Access specific value from HashMap
		System.out.println("Access 102 key value from hashmap:"+ hm.get(102));
		
		//Accessing all the keys from HashMap
		System.out.println("Access all the keys from map:"+ hm.keySet());
		
		//Accessing all the values from HashMap
		System.out.println("Access all the values from map:"+ hm.values());
		
		
		
		//Read HashMap using for...each loop
		System.out.println("Read hashmap using for...each loop");
		for(Integer key:hm.keySet())
		{
			System.out.println(key+" "+hm.get(key));
		}
		
		//Read HashMap using Iterator
		System.out.println("Read hashmap using Iterator");
		
		Iterator itr =hm.keySet().iterator();  // or Iterator<Integer> itr =hm.keySet().iterator();
		
		while(itr.hasNext())
		{
			Integer key=(Integer) itr.next(); // or Integer key=itr.next();
			
			System.out.println(key+" "+hm.get(key));
		}
		
		//Clear the HashMap
		hm.clear();
		System.out.println("Is the map Empty?:"+hm.isEmpty());
		
	}

}
