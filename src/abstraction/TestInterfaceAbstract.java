package abstraction; 

interface shape
{
	public void draw();
	public void display();
	
	default void run()
	{
		System.out.println("default method");
	}
}
class Circle implements shape
{
  public void draw()
  {
	  System.out.println("drawing circle");
  }
  public void display()
  {
	  System.out.println("Show circle");
  }
  public void square()
  {
	  System.out.println("drawing square");
  }
  
}
public class TestInterfaceAbstract {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		shape s = new Circle();
		s.draw();
		s.display();
		s.run();
		
		Circle c =new Circle();
		c.square();

	}

}
