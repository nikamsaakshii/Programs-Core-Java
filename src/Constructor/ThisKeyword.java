package Constructor;
class Busticket1
{
	String passengerName;
	String destination;
	int ticketNo;
	
	public Busticket1(String passengerName,String destination,int ticketNo)
	{
		this.passengerName = passengerName;
		this.destination = destination;
		this.ticketNo = ticketNo;

		
	}
	public void display()
	{
		System.out.println("passengerName :"+passengerName);
		System.out.println("destination :"+destination);
		System.out.println("ticketNo :"+ticketNo);
		
	}
}
public class ThisKeyword {

	public static void main(String[] args) {
Busticket1 b =new Busticket1("Sakshi","Pune",10);
		
		System.out.println("passenger : "+b.passengerName);
		System.out.println("destination : "+b.destination);
		System.out.println("ticketNo : "+b.ticketNo);


	}

}
