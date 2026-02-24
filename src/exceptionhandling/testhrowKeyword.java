package exceptionhandling;

public class testhrowKeyword {
	
	public static void validate(int age)
	{
		if(age<18)
		{
			throw new ArithmeticException("the person is not allow to  voting");
			
		}
		else 
		{
			System.out.println("Invalid voting age");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			validate(21);
			
		}catch (Exception e){
			System.out.println(e);
		}
		
		System.out.println("rest of code");

	}

}
