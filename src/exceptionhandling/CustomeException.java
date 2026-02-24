package exceptionhandling;

class SakshiException extends Exception
{
	public SakshiException(String msg)
	{
		super (msg);
	}
}

public class CustomeException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try 
		{
			throw new SakshiException("own Exception");
		}
		catch(Exception e)
		{
			System.out.println(e);
		}

	}

}
