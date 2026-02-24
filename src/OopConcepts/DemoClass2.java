package OopConcepts;

class Student
{
	static void name()
	{
		System.out.println("this is student property");
	}

	public Student() {
		// TODO Auto-generated method stub
		
	}
}
public class DemoClass2 
{
	public static void display()
	{
		System.out.println("This a userdefined method");
	}
	
	static void goOut()
	{
		System.out.println("this is static method");
	}


	public static void main(String[] args) 
	{
		DemoClass2 d = new DemoClass2();
		//d.dislpay();
		
		Student.name();
		
		

	}

}
