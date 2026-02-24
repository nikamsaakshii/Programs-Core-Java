package threaddemo;

public class threadName extends Thread

	

{
	public void run()
	{
		System.out.println(Thread.currentThread());
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		threadName t1 = new threadName();
		threadName t2 = new threadName();
		threadName t3 = new threadName();
		
		System.out.println("name of thread t1 : "+t1.getName());
		System.out.println("name of thread t2 : "+t2.getName());
		System.out.println("name of thread t3 : "+t3.getName());
		
		t1.start();
        t2.start();
		t3.start();
		
		t1.setName("Fortune");
		System.out.println("name of thread t1 : "+t1.getName());
		System.out.println("name of thread t2 : "+t2.getName());
		System.out.println("name of thread t3 : "+t3.getName());
		
		
		
	}

}
