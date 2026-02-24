package Multilevelinheritance;
class Animal
{
	public void eat() 
	{
	
	System.out.println("animal is eating");
	}
}
class Mammal extends Animal
{
	public void Walk()
	{
		System.out.println("Mammal is Walking");
	}
}
class Dog extends Mammal
{
	public void bark()
	{
		System.out.println("dog is barking");
	}
}


public class MultiEx1 {
	
	

}
