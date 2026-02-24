package abstraction;

interface MyInterface1
{
	default void show()
	{
		System.out.println("show mwthod");
	}
	default void display()
	{
		System.out.println("display mwthod");
	}
	default void printDetails()
	{
		System.out.println("private mwthod");
	}
	
}
class PrivInterface implements MyInterface1
{
	public  void nam()
	{
		System.out.println("child method");
	}
}


public class TestPrivateInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PrivInterface p = new PrivInterface();
		p.display();
		p.show();
		p.printDetails();
		
	}

}
