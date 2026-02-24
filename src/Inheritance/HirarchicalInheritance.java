package Inheritance;
class Device
{
	public void turnOn()
	{
		System.out.println("Device is turn on");
	}
}
class phone extends Device
{
	public void call()
	{
		System.out.println("phone is making call");
	}
}
class Laptop extends Device
{
	public void compile()
	{
		System.out.println("Laptop is compoling code");
	}

}

public class HirarchicalInheritance {
	public static void main(String[] args) {
		phone p= new phone();
		p.call();
		p.turnOn();
		 Laptop lp= new Laptop();
		 lp.compile();
	}

}
