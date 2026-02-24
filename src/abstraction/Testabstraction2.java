package abstraction;

abstract class Vehicles
{
	abstract void run();
	abstract void show();
	
	public void display()
	{
		System.out.println("Non abstract method");
	}
}
class Cars extends Vehicles
{
	public void run()
	{
		System.out.println("Bike is runing");
	}
	public void show()
	{
		System.out.println("Non abstract method");
	}

}


public class Testabstraction2 {

	public static void main(String[] args) {
		Vehicles v = new Cars();
		v.run();
		v. display();

	}

}
