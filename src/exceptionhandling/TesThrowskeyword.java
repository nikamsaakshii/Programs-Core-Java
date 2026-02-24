package exceptionhandling;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class TesThrowskeyword {
	
	static void readFile() throws FileNotFoundException
	{
		 
		FileReader fr = new FileReader("text.txt");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			readFile();
			
			 
		}catch (Exception e) {
			System.out.println(e);
		}
		
		System.out.println("rest of code");

	}

}
