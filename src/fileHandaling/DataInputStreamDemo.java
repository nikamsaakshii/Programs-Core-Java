package fileHandaling;

import java.io.DataInputStream;
import java.io.FileInputStream;

public class DataInputStreamDemo {

	public static void main(String[] args)
	{
	 try
	 {
		 FileInputStream fin = new FileInputStream ("C:\\File Data\\test.txt");
		 
		 DataInputStream din = new DataInputStream(fin);
		 
		 int count = fin.available();
		 
		 byte[]arr = new byte[count];
		 
		 din.read(arr);
		 
		 for(byte bt : arr)
		 {
			 char k =(char)bt;
			 
			 System.out.print(k +" ");
		 }
		 
		 //arr[0]=10;
		 //arr[1]=20;
		 //arr[2]=30;
		 
		 din.read(arr);
	 }
	 catch(Exception e)
	 {
		 System.out.println(e);
	 }

	}

}
