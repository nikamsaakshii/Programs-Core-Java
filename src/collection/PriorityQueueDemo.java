package collection;

import java.util.PriorityQueue;

public class PriorityQueueDemo {

	public static void main(String[] args) {
     PriorityQueue<String> pq = new PriorityQueue<String>();
		
	
		
		pq.add("Apple"); 
		pq.add("Banan"); 
		pq.add("Orenge"); 
		pq.add("Grapes"); 
		 
		
		pq.offer("Gava");
		System.out.println("add Element of Queue "+pq);
		
		System.out.println("print head of queue : "+pq.peek());
		System.out.println("print head  queue : "+pq.element());
		
		pq.poll();
		System.out.println("after deleting print queue:  "+pq);
		
		pq.remove();
		System.out.println("after removing print queue : "+pq);
		
		
		
		
		
		
		

	}

}
