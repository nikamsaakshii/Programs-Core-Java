package Constructor;
class Busticket
{
	String passengerName;
	String destination;
	int ticketno;
	
	public Busticket(String p,String d,int t)
	{
		passengerName=p;
		destination=d;
		ticketno=t;
	}
}
public class Parameterized {

	public static void main(String[] args) {
		Busticket b =new Busticket("Sakshi","Pune",10);
		
		System.out.println("passenger : "+b.passengerName);
		System.out.println("destination : "+b.destination);
		System.out.println("ticketno : "+b.ticketno);

	}

}
