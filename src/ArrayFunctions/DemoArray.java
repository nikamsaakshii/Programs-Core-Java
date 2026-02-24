package ArrayFunctions;

public class DemoArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {10,20,30,40,50};
		System.out.println(a[3]);
		
		System.out.println();
		for(int i=0;i<a.length;i++)
		{
			System.out.print(a[i] +" ");
		}
		System.out.println();
		String Fruits[] = {"Apple","Banan","Orange","cherry"};
		
		for(int i =0; i<Fruits.length;i++)
		{
			System.out.println(Fruits[i] +" ");
		}
		
		System.out.println("Using for each loop");
		for(String f:Fruits)
		{
			System.out.print(f +" ");
		}
		
		System.out.println("Reverse Array");
		for(int i= 0;i>Fruits.length;i--);

	}

}
