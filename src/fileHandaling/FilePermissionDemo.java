package fileHandaling;

import java.io.File;

public class FilePermissionDemo {

	public static void main(String[] args) {
		try 
		{
			File f1 = new File("C:\\File Data\\sample.txt");
			
			

			
			
			
			f1.setReadable(true);
			//f1.setWritable(false);
			//f1.setExecutable(false);
			
			System.out.println("Is file Readable: "+f1.canRead());
			System.out.println("Is file writeable: "+f1.canWrite());
			System.out.println("Is file Executable: "+f1.canExecute());
		}
		catch(Exception e)
		{
			System.out.println(e);
		}

	}

}
