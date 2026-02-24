package collection;

import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args)
	{
		LinkedList<String> l1 = new LinkedList<String>();
		
		l1.add("Sakshi");
		l1.add("Shreya");
		l1.add("Pratiksha");
		l1.add("Vaishnavi");
		l1.add("Shubhangi");
		
		System.out.println("print the list : "+l1);
		
		l1.addFirst("Akansha");
		System.out.println("add element at first position : "+l1);
		
		l1.addLast("Aadinath");
		System.out.println("add element at last position : "+l1);
		
		l1.push("Viren");
		System.out.println("push element at first position : "+l1);
		
		
		
		

	}

}
