package OopConcepts;
class Animal
{
	String name = "Genric Animal";
}
class Dog extends Animal
{ 
	String name = "Marfi";
	public void printName()
	{
		System.out.println("child name : "+name);
		System.out.println("parent name : "+super.name);
	}
}
public class CallingParentClassObject {

	public static void main(String[] args) {
		Dog d = new Dog();
		d.printName();
		
		

	}

}
