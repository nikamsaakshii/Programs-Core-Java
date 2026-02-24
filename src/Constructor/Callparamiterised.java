package Constructor;
class CallParameterMethod
{
	public void display(int b)
	{
		System.out.println("hello from display " +b);
	}
	public void show(int a)
	{
		this.display(a);
		System.out.println("hello from show " +a);
	}
	
	
}
public class Callparamiterised {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CallParameterMethod m = new CallParameterMethod();
		m.show(10);
		//CallParameterMethod m = new CallParameterMethod();
		//m.show(20);
		
		
		
		//System.out.println("m.display(10)");
	}

}
