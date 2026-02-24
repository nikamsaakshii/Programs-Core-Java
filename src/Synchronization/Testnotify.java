package Synchronization;


class NotTest
{
	synchronized void waitingMethod()
	{
		System.out.println(Thread.currentThread().getName() + "is waiting");
		try
		{
			wait();
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		System.out.println(Thread.currentThread().getName() + "resumed");
	}
	synchronized void notifyMethod()
	{
		System.out.println("notify all method");
		notifyAll();
	}
}
class MythreadDemo extends Thread
{
	NotTest t;
	
	 MythreadDemo(NotTest t)
	    {
	        this.t = t;
	    }
	
	public void run()
	{
		t.waitingMethod();
	}
}
public class Testnotify {

	public static void main(String[] args) {
	
		NotTest obj = new NotTest();
		
		MythreadDemo t1 = new MythreadDemo(obj);
		MythreadDemo t2 = new MythreadDemo(obj);
		
		t1.setName("thread -1");
		t2.setName("thread -2");
		
		t1.start();
		t2.start();
		
		try {
			Thread.sleep(1000);
		}catch(Exception e) {
			System.out.println(e);
		}
		
		obj.notifyMethod();
		}

}
