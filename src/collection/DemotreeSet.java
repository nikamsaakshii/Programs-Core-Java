package collection;

import java.util.TreeSet;

public class DemotreeSet {

	public static void main(String[] args) {
		TreeSet<Integer> t1 = new TreeSet<Integer>();
		
		t1.add(27);
		t1.add(26);
		t1.add(21);
		t1.add(16);
		t1.add(19);
		t1.add(18);
		t1.add(17);
		
		System.out.println(t1);
		t1.pollFirst();
		System.out.println("poll first : "+t1);
		
		t1.pollLast();
		System.out.println("poll last : "+t1);
		t1.descendingSet();
		System.out.println("Reverse order : "+t1);
		
		System.out.println("head set : "+t1.headSet(19, true));
		System.out.println("tail Set : "+t1.tailSet(19,false));
		System.out.println("sub set : "+t1.subSet(18, true,26,true));
		System.out.println("Higher of 19 : "+t1.higher(19));
		System.out.println("lower of 19 : "+t1.lower(19));
		
		System.out.println("ceiling of 25 : "+t1.ceiling(25));
		System.out.println("floor of 5 : "+t1.floor(25));

		

	}

}
