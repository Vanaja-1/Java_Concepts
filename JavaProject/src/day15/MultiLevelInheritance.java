package day15;

class devices
{
	
		void powerOn()
		{
			System.out.println("Power on...");
		}
}	
class mobile extends devices
{
	void call()
	{
		System.out.println("calling from mobile...");
	}
}
class smartphone extends mobile
{
	void browse()
	{
		System.out.println("browsing from smartphone...");
	}
}


public class MultiLevelInheritance {

	public static void main(String[] args) {
		
		smartphone sp= new smartphone();
		sp.powerOn();
		sp.call();
		sp.browse();
		

	}

}
