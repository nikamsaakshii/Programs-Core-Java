package collection;

import java.util.Vector;

public class VectorDemo {

	public static void main(String[] args) 
	{
		Vector<String> v1 = new Vector<String>();
		
		v1.add("Tigo");
		v1.add("Altroz");
		v1.add("Harrier");
		v1.add("Punch");
		v1.add("Safari");
		v1.add("Curve");
		
		System.out.println(v1);
		
		
		System.out.println("Retrive First Element : "+v1.firstElement());
		
		
		System.out.println("Retrive last Element : "+v1.lastElement());
		
		System.out.println("Random number :"+v1.elements());
		
		System.out.println("Retrive specific element : "+v1.elementAt(4));
		
		System.out.println("Retrive  element : "+v1.remove(2));
		
		//System.out.println("Retrive  element : "+v1.removeElementAt(1));
		v1.removeElementAt(1);
		System.out.println(v1);
		
	
		
		
		
		
		

	}

}
