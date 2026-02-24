package threaddemo;
class ThreadDemo implements Runable
{
	public void run()
	{
		System.out.println("thread is running");
	}
}

public class UsingRunable 

{
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ThreadDemo t1 = new ThreadDemo();
		
		Thread t2 = new Thread(t1);
		
		t2.start();
	}

}
