package threaddemo;

public class TestDaemon extends Thread
{
	public void run()
	{
		
		if(Thread.currentThread().isDaemon()) //t1.isdaemon
		{
			
		System.out.println("Daemon thread execute");
		}
		else
		{
		System.out.println("User thread execute");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TestDaemon t1 = new TestDaemon();
		TestDaemon t2 = new TestDaemon();
		TestDaemon t3 = new TestDaemon();
		
		t1.setDaemon(false);
		
		t1.start();
		t2.start();
		t3.start();
		
		

	}

}
