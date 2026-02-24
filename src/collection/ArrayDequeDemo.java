package collection;
import java.util.ArrayDeque;

public class ArrayDequeDemo {

	public static void main(String[] args) {
		ArrayDeque<String> ad = new ArrayDeque<String>();
		
		ad.add("Apple"); 
		ad.add("Banan"); 
		ad.add("Orenge"); 
		ad.add("Grapes"); 
		
		System.out.println("Array Deque : "+ad);
		
		ad.offer("Guva");
		System.out.println("After adding ArrayDeque : "+ad);
		
		ad.offerFirst("litich");
		System.out.println("After adding head element ArratDeque : "+ad);
		
		ad.offerLast("litich");
		System.out.println("After adding tail element ArratDeque : "+ad);
		
		ad.remove();
		System.out.println("After Removing element arrayDeque : "+ad);
		
		ad.poll();
		System.out.println("After remove element arrayDeque : "+ad);
		
		ad.pollLast();
		System.out.println("After adding head element ArrayDeque: "+ad);
		
		
		

	}

}
