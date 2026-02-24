package abstraction;
abstract class Vehicle
{
	abstract void run();
}
class Car extends Vehicle
{
	public void run()
	{
		System.out.println("Bike is runing");
	}

}

public class TestAbstraction {

}
