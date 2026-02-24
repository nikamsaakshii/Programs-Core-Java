package Constructor;
class TestStudents
{
	
	int rollNo;
	String name,course;
	float fee;
	
	public TestStudents(int rollNo,String name,String course)
	{
		
		this(rollNo,name);
		this.course = course;
		
	}
	public TestStudents(int rollNo,String name)
	{
		
		this.rollNo =rollNo;
		this.name =name;
		
		
	}
	
	public TestStudents(int rollNo,String name,String course,float fee)
	{
	    this(rollNo,name,course);//reusing the constructor or constructor chaining
		this.fee = fee;
	}
	public void display() 
	{
		System.out.println("roll number : "+rollNo);
		System.out.println("std name :"+name);
		System.out.println("std course : "+course);
		System.out.println("std fee : "+fee);
	}
	
}
public class ConstructorChaining {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TestStudents t = new TestStudents(101,"Riya","MCA");
		t.display();
		
		TestStudents t1 = new TestStudents(101,"Siya","MCA",3000);
		t1.display();
		

		TestStudents t2 = new TestStudents(102,"priya");
		t2.display();
		
		
	}
	

}
