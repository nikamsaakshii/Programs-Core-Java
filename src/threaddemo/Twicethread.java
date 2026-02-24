package threaddemo;

public class Twicethread extends Thread
{
	public void run()
	{
		System.out.println("Thread exception");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Twicethread t = new Twicethread();
		t.run();

	}

}
