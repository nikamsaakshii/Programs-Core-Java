package Constructor;
class Sample

{
	int id;
	String name;
	
	public Sample(int id,String name)
	{
		this.id = id;
		this.name =name;
		
	}
	public void display(Sample obj)
	{
		System.out.println("Display method executed");
		System.out.println("Id :"+id +" "+"Name :"+name);
	}
	public void show()
	{
		
		System.out.println("show method executed");
		display(this);
	}
	public void info()
	{
		System.out.println("info method executed");
		//display(this);
	}
	
}
public class PassMethodArgument {

	public static void main(String[] args) {
		Sample s = new Sample(101,"jhon");
        s.show();
        
        /*Sample s1 = new Sample(101,"jhon");
        s1.show();*/
        
        Sample s2 = new Sample(102,"Siya");
        s2.info();
        
        
	}

}
