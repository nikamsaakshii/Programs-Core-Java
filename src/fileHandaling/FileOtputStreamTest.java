package fileHandaling;

import java.io.FileOutputStream;

public class FileOtputStreamTest {

	public static void main(String[] args) {
		{
			try {
				FileOutputStream fs = new FileOutputStream("C:\\File Data\\test");
				
				String s = "File handling programming";
				
				byte b[] = s.getBytes();
				fs.write(b);
				fs.close();
				
				System.out.println("success");
				
				
			}
			catch (Exception e)
			{
				
				System.out.println(e);
			}
			}

	}

}
