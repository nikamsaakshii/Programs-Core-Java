package collection;

import java.util.ArrayList;

public class MethodsTest {

	public static void main(String[] args) {
		ArrayList a1 = new ArrayList();
		  a1.add("BCA");
		  a1.add("BCS");
		  a1.add("MCA");
		  a1.add("MBA");
		  a1.add("MCS");
		  
		 System.out.println("checks array list is empty : "+a1.isEmpty());
		  
		  System.out.println("checks size of list : "+a1.size());
		  
		  System.out.println("clone the list : "+a1.clone());
		  
		  System.out.println("checks last elements : "+a1.lastIndexOf("MCA"));
		  
		  Object[] arr = a1.toArray();
	        System.out.println("Array elements:");
	        for (Object obj : arr) {
	            System.out.println(obj);
	        }
	  }  

}
