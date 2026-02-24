package fileHandaling;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import java.io.FilterInputStream;

public class ReadDataFromFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			FileInputStream fs = new FileInputStream("C:\\File Data\\test");
			
		    int i;
		    while((i = fs.read()) != -1)
		    {
		    	System.out.print((char)i);
		    }
			fs.close();
			
			
			
			
		}
		catch (Exception e)
		{
			
			System.out.println(e);
		}
	}

}
