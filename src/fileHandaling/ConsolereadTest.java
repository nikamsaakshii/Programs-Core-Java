package fileHandaling;

import java.io.Console;

public class ConsolereadTest {

	public static void main(String[] args)
	{
		try {
			Console c = System.console();
		
			
			//System.out.println("Enter Your Name: ");
			String name = c.readLine();
			
			System.out.println("Thank you "+name);

			
		}catch (Exception e)
		{
			System.out.println(e);
			
		}
	}

}
