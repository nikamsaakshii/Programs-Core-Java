package fileHandaling;

import java.io.BufferedInputStream;
import java.io.FileInputStream;

public class BufferedInputStreamDemo {

	public static void main(String[] args)
	{
		
			try
			{
				FileInputStream fis = new FileInputStream("C:\\File Data\\test.txt");
				BufferedInputStream bis = new BufferedInputStream(fis);
				
				int j;
				
				while((j = bis.read())!=-1)
				{
					System.out.print((char)j);
				}
				fis.close();
				bis.close();
				
			
			
			}
			catch (Exception e)
			{
				System.out.println(e);
				
				
			}
			
		}
		
}
