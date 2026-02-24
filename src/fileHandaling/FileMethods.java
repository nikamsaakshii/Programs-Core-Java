package fileHandaling;

import java.io.File;

public class FileMethods {

	public static void main(String[] args) {
		try 
		{
			File f1 = new File("C:\\File Data\\sample.txt");
			
			if(f1.delete())
			{
				System.out.println("File name "+f1.getName() +" is delete");
				
			}
			else
			{
				System.out.println("Error occured during deletion");
			}
					

			System.out.println("path of file: "+f1.getAbsolutePath());
			System.out.println("Do we have read a data: "+f1.canRead());
			System.out.println("Do we have Write a data: "+f1.canWrite());
			System.out.println("Lenfth of character: "+f1.length());
			
		}
		catch(Exception e)
		{
			System.out.println(e);
		}

	}

}
