package day23;

import java.util.HashMap;

class Book
{
	int id,qty;
	String name, Author;
	
	Book(int id, int qty, String name, String Author)
	{
		this.id=id;
		this.qty=qty;
		this.name=name;
		this.Author=Author;
	}

	
}


public class HashMapWithObjects {

	public static void main(String[] args) {
		
		
		Book b1= new Book(101,2,"Tony", "John");
		Book b2= new Book(102,1,"John", "Samith");
		Book b3= new Book(103,4,"Kally", "paul");
		Book b4= new Book(104,2,"SMith", "Lase");
		
		HashMap<Integer,Book> hm= new HashMap<Integer,Book>();
		
		hm.put(1,b1);
		hm.put(2, b2);
		hm.put(3, b3);
		hm.put(4, b4);
		
		for(Integer key:hm.keySet())
		{
			Integer id=hm.get(key).id;
			System.out.println(key+" "+hm.get(key));
		}
		

		
		
	}

}
