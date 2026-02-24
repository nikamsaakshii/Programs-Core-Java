package OopConcepts;

class Addition
{
	public int add(int a,int b)
	{
		return a+b;
		
	}
}
class TestAddition extends Addition
{
	@Override
	public int add(int a,int b)
	{
		System.out.println("calling parent class method :"+super.add(12, 24));
		
		return a+b;
	}
}
class DemoAddition extends Addition
{
	@Override
	public int add(int a,int b)
	{
		return a+b;
	}
	
}

public class MethodOverriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Addition a;
		a=new TestAddition();
		System.out.println(a.add(30, 40));
		
		a=new DemoAddition();
		System.out.println(a.add(30, 40));
		
		a = new Addition();
		System.out.println(a.add(10, 20));
		

	}

}
