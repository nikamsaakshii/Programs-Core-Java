package Constructor;
class ConstructorCall
{
	public ConstructorCall() //default
	{
		System.out.println("default constructor");
	}
	public ConstructorCall(int id)  // 
	{
		this();
		System.out.println("parameterised : "+id);
	}
}
public class CallConstructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConstructorCall c= new ConstructorCall(10);
		

	}

}
