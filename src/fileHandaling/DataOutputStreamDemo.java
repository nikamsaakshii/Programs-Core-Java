package fileHandaling;

import java.io.DataOutputStream;
import java.io.FileOutputStream;

public class DataOutputStreamDemo {

	public static void main(String[] args)
	{
		try
		{
			FileOutputStream fout = new FileOutputStream("C:\\File Data\\test.txt");
			
			DataOutputStream dout = new DataOutputStream(fout);
			
			dout.write(65);
			dout.flush();
			dout.close();
		}
		catch (Exception e)
		{
			System.out.println(e);
		}
		System.out.println("File write Successful");

	}

}
