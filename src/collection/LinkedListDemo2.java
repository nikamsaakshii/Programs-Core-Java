package collection;

import java.util.LinkedList;

public class LinkedListDemo2 {

	public static void main(String[] args) {
		LinkedList<Integer> l1 = new LinkedList<Integer>();
		
		l1.add(110);
		l1.add(120);
		l1.add(130);
		l1.add(140);
		l1.add(150);
		System.out.println("print the list : "+l1);
		
		l1.offer(160);
		System.out.println("Add the element : "+l1);
		
		l1.offerLast(170);
		System.out.println("Add the element at first : "+l1);
		
		System.out.println("Retrive element at particular index : "+l1.get(0));
		
		System.out.println("Retrive the last element : "+l1.getLast());
		
		System.out.println("Retrive element at first : "+l1.getFirst());
		
		System.out.println("Return first element : "+l1.peek());
		
		System.out.println("Return first element : "+l1.peekFirst());
		
		System.out.println("Return last element  : "+l1.peekLast());
		
		System.out.println("remove first element : "+l1.remove());
		
		System.out.println("remove element from specific index : "+l1.remove(1));
		
		System.out.println("remove first element : "+l1.removeFirst());
		
		System.out.println("remove last element : "+l1.removeLast());
		System.out.println("print the list : "+l1);
		
		
		
		
		
		

	}

}
