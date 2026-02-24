package collection;
import java.util.Stack;

public class StacDemo {

	public static void main(String[] args) {
		Stack<Integer> s1 = new Stack<Integer>();
		
		boolean res = s1.empty();
		System.out.println("Is Stack Empty : "+res);
		
		s1.push(5); 
		s1.push(50); 
		s1.push(42); 
		s1.push(29); 
		s1.push(31); 
		
		System.out.println("Element of stack "+s1);
		
		s1.pop();
		System.out.println("After deleting Element of stack : "+s1);
		
		s1.pop();
		s1.pop();
		System.out.println("After deleting Multiple element of stack :"+s1);
		
		System.out.println("Top of element of stack: "+s1.peek());
		System.out.println("Index of 50 element of stack: "+s1.search(60));
		
		
		

	}

}
