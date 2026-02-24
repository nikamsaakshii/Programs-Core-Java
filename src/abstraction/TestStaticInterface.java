package abstraction;
interface Drawable
{
	public void draw();
	
	
	static int cube(int a)
	{
		return a*a*a;
	}
	default void show()
	{
		System.out.println("default method");
	}
}
class Rectangle implements Drawable
{
	public void draw()
	{
		System.out.println("Drawing rectangle");

	}
}

public class TestStaticInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub d 
		Drawable d = new Rectangle();
		d.draw();
		d.show();
		
		
		
 


		
		
		

	}

}
