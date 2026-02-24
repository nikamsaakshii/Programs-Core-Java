package OopConcepts;

class Students1
{
	private String name; //data hiding
	
	public void setName(String name)
	{
		this.name = name;  //set name method
	}
	public String getName()
	{
		return name;
	}
}

public class TestEncapsulation {

	public static void main(String[] args) {
		Students1 s = new Students1 ();
		s.setName("jhon"); //set the name -setter
		System.out.println(s.getName()); //get the name -getter

	}

}
