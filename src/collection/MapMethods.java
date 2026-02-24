package collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class MapMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//System.out.println("");
		HashMap m1 = new HashMap();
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
				m1.remove(3);
				System.out.println("After removing Hash map : "+m1);
				

				System.out.println("Return keys from Hash map : "+m1.keySet());
				
				System.out.println("Return key true pr false Hash map : "+m1.containsKey(4));
				
				System.out.println("Ram is exists in Hash map : "+m1.containsValue(3));
				
				System.out.println("Get value of 3nd key Hash map : "+m1.get(2));
			
				m1.replace(4,"Bholenath");
			
				System.out.println("Return true or false from Hash map : "+m1.keySet());
				

	}

}
