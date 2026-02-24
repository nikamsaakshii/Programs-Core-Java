package threaddemo;

public class ExecutionRun extends Thread

{
	public void run()
	{
		for(int i =0; i<5; i++)
		
		{
	
	
	
	try {
		
		Thread.sleep(500);
		
	}catch(Exception e)
	{
		System.out.println(e);
	}
	
		System.out.println(i);
	}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Execution e1 = new Execution 

	}

}
