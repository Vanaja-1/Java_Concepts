package day14;

public class ObjectCount {
	
	static int objectcount=0;
	
	
	ObjectCount()
	{
		objectcount++;
	}
	
	static int getObjectCount()
	{
		return objectcount;
	}
	

	public static void main(String[] args) {
		

		ObjectCount obj1= new ObjectCount();
		ObjectCount obj2= new ObjectCount();
		ObjectCount obj3= new ObjectCount();
		ObjectCount obj4= new ObjectCount();
		//ObjectCount obj5= new ObjectCount();

		
		System.out.println(getObjectCount());

	}

}
