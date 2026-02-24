package collection;

import java.util.EnumMap;

enum color{Green,Saffron,blue,Red,Yellow}

public class EnumratedMapTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		EnumMap<color, String> map = new EnumMap<>(color.class);

		map.put(color.Green, "1");
		map.put(color.Saffron, "2");
		map.put(color.Red, "3");
		
		System.out.println(map);
		
		
		

	}

}
