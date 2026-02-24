package OopConcepts;

class Human
{
	// data member
	String name;
	int age;
	
	public void displayInfo()
	{
		System.out.println("name of human is: "+name);
		System.out.println("Age of human is :"+age);
	}
}

public class SetValueOfVariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	//creating object
		Human h=new Human();
		h.name ="jhon"; //setting data member
		h.age =21;
		
		h.displayInfo(); //calling member function
		
		System.out.println(h.age);
		System.out.println(h.name);

	}

}
