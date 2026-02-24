package collection;

import java.util.ArrayList;
import java.util.Iterator;

public class ListTest {

	public static void main(String[] args) {
		ArrayList a1 = new ArrayList();
		
		a1.add(101);
		a1.add("Sakshi");
		a1.add("Female");
		a1.add("Pune");
		a1.add(67.99);
		a1.add("pune");
		
		//a1.add(1,"Mahii");
		//System.out.println("Original array list : " +a1);
		
		a1.set(1, "Priya"); //replace element at specific index 
				
		System.out.println(a1);
		
		
		
		
		//===================================================================
		
		
		ArrayList a2 = new ArrayList();
		a2.add("Radha");
		a2.add("Female");
		
		a1.addAll(a2); //adding data from another collection
		System.out.println("After Replace array list: "+a1);
		
		System.out.println("get element of indexing : "+a1.get(4));
		
		
		/*Iterator itr = a1.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}*/
		

	}

}
