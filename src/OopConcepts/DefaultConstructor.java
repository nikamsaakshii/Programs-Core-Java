package OopConcepts;
class StudentTest
{
	int id;
	String name;
	double marks;
	
	public StudentTest(int i, String n, double m)
	{
		id = i;
		name = n;
		marks = m;
	}
	public void display()
	{
		System.out.println("ID: " + id + " Name: " + name + " Marks: " + marks);
	}
	
}
public class DefaultConstructor {

	public static void main(String[] args) 
	{
		StudentTest s = new StudentTest(1, "Amit", 85.5);
		
		s.display();

	}

}
