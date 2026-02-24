package collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class MapDemo {

	public static void main(String[] args) {
		
		HashMap m1 = new HashMap();
		//System.out.println("");
		
		m1.put(1, "Ram");
		m1.put(2, "Krishna");
		m1.put(3, "Harish");
		m1.put(4, "Mahadev");
		
		System.out.println("hash map : "+m1);
		
		Set s = m1.entrySet();
		
		Iterator it = s.iterator();
		
		while(it.hasNext())
		{
			Map.Entry entery = (Map.Entry)it.next();
			//System.out.println(entry.getKey() +" "+entry.getValue());
			System.out.println(entery);
		}
		
		
		

	}

}
