package day15;


//Parent
class Animal
{
	void eat()
	{
		System.out.println("Animal is eating...");
	}
}

//Child 1
class Dog extends Animal
{
	void bark()
	{
		System.out.println("Dog is barking...");
	}
}

//Child2
class Cat extends Animal
{
	void meow()
	{
		System.out.println("Cat is meowing.....");
	}
}


public class HierarchicalInheritance {

	public static void main(String[] args) {
		
		Animal animal = new Animal();
		animal.eat();
		
		
		Dog dog= new Dog();
		dog.bark();
		dog.eat();
		
		Cat cat = new Cat();
		cat.eat();
		cat.meow();
		
		Animal a = new Dog();
		a.eat();
		
		Animal ab= new Cat();
		ab.eat();
		
		
		

	}

}
