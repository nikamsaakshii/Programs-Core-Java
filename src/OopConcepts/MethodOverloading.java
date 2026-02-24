package OopConcepts;
class SearchService

{
	
	public void search(String name)
	{
		System.out.println("searching by name");
	}
	public void search(int id)
	{
		System.out.println("searching by ID");
		
	}
	public void search(String name,String City)
	{
		System.out.println("search by name and City: "+name+" "+City);
	}
	
}

public class MethodOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SearchService s = new SearchService();
		s.search("tab");
		s.search(1000);
		s.search("T-shirt","delhi");

	}

}
