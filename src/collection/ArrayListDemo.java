package collection;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListDemo {

	public static void main(String[] args) {
	  ArrayList a3 = new ArrayList();
	  a3.add(10);
	  a3.add(45);
	  a3.add(56);
	  a3.add(20);
	  a3.add(67);
	  
	  System.out.println("Original Array : "+a3);
	  
	  Collections.sort(a3);
	  System.out.println("sorted array list : "+a3);
	  
	  //=======================================================
	  
	  ArrayList a4 = new ArrayList();
	  
	  a4.add("Nilesh");
	  a4.add("Meghana");
	  a4.add("Rutuja");
	  a4.add("Pratiksha");
	  a4.add("Shreya");
	  
	  System.out.println("Original Array list : "+a4);
	  
	  Collections.sort(a4);
	  System.out.println(" Ascending sorted Array List : "+a4);
	  
	  Collections.sort(a4, Collections.reverseOrder());
	  System.out.println(" descending sorted list : "+a4);
	  
	  System.out.println();
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	}

}
