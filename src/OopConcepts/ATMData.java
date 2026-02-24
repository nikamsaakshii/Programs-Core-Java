package OopConcepts;

class ATMAccount
{
	private int pin;
	private double balance;
	
	public void setPin(int pin)
	{
		this.pin = pin ;
	}
	public double getBalance(int enterPin)
	{
		if(this.pin == enterPin)
		{
			return balance;
		}
		else
		{
			System.out.println("Incorrect pin!");
			return -1;  //invalid response
		}
	}
	public void credited(int enterPin,double amount)
	{
	if(enterPin == pin)
	{
		balance = balance + amount;
		System.out.println("Deposited : "+amount);
	}
	else
	{
		System.out.println("wrong pin!");
	}
	}
	public void withdrow(int enterPin,double amount)
	{
		if(enterPin == pin)
		{
			balance = balance - amount;
			System.out.println("withdrow : "+amount);
		}
		else
		{
			System.out.println("wrong pin!");
		}
	}
	
}
public class ATMData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ATMAccount a = new ATMAccount();
		a.setPin(1111);  //setting the pin
		a.credited(1111, 10000);	//credited
		a.withdrow(1111, 200); 		//withdrow
		System.out.println("Balance is :"+a.getBalance(1111)); //check balance

	}

}
