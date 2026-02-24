package Synchronization;

class PrintDetailes
{
	public static synchronized void printMessage(String s)
	{
		for(int i =1; i<=5; i++)
		{
			System.out.println("Good night");
			System.out.println(s);
			
			try
			{
				Thread.sleep(1000);
			}
			catch(Exception e)
			{
				System.out.println(e);
			}
		}
	}
}
class Mythread111 extends Thread
{
	PrintDetailes d;
	String s;
	
	public Mythread111(PrintDetailes d, String s)
	{
		this.d=d;
		this.s=s;
	}
	public void run()
	{
		d.printMessage(s);
	}
	
	  
}

public class TestStaticSynchronization {

	public static void main(String[] args) {
	
	PrintDetailes obj1 = new PrintDetailes();
	PrintDetailes obj2 = new PrintDetailes();
		
		Mythread111 t1 = new Mythread111(obj1,"Siya");
		Mythread111 t2 = new Mythread111(obj2,"Ram");
		
		t1.start();
		t2.start();
	}
}


