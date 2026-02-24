package loops;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=454;
		int rev =0;
		int temp=num;
		
		while(num>0)
		{
			int rem=num%10;
			rev = rev *10+rem;
			num=num/10;
		}
		if(temp ==rev)
		{
			System.out.println("Number is Palyndrome");
		}
		else
		{
			System.out.println("Number is not palyndrome");
		}
		

	}

}
