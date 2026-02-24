package fileHandaling;

import java.io.ByteArrayInputStream;

public class ByteArrayInputStreamDemo {

	public static void main(String[] args)
	{
		try
		{
			byte buf[] = {35,36,38,34};
			
			ByteArrayInputStream bout = new ByteArrayInputStream(buf);
			
			int k=0;
			
			while((k=bout.read()) != -1)
			{
				char ch = (char)k;
				
				System.out.println("Ascii value of character is : "+k +"character is : "+ch);
			}
			
		}
		catch (Exception e)
		{
			System.out.println(e);
		}
		

	}

}
