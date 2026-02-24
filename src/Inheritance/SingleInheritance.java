package Inheritance;

class person
{
	public void ShowName()
	{
		System.out.println("Name : Jhon Doe");
	}
}
class Employee extends person
{
	public void ShowJob()
	{
		System.out.println("Job : Software Devloper");
	}

}

public class SingleInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp = new Employee();
		emp.ShowName();
		emp.ShowJob();
		
		//employee is a person
		

	}

}
