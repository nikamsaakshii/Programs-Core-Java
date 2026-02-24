package Inheritance;

class Calculator
{
	public int add(int a,int b)
	{
		return a + b;
	}
	public int add(int a, int b,int c)
	{
		return a+b;
	}
	public float add(float a,float b)
	{
		return a+b;
	}
	public double add(double a,double b)
	{
		return a+b;
		
	}
	}
public class polymorphism {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculator c = new  Calculator();
		int res = c.add(12,20);
		int res1 = c.add(33,56,46);
		float res2 = c.add(23.5F,78.9F);
		double res3 = c.add(12.4567231, 45.6789498);
		
		System.out.println("1st method :"+res);
		System.out.println("2nd method: "+res1);
		System.out.println("3rd method: "+res2);
		System.out.println("4th method: "+res3);

	}

}
