package threaddemo;

public class DemoThreadLifeCycle extends Thread

{
	public void run()
	{
		System.out.println("Running thread");
	}
	public static void main(String[] args)
	{
		DemoThreadLifeCycle t = new DemoThreadLifeCycle();
		
		System.out.println("born state ");
	}



}


