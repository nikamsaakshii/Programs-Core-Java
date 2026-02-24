package ArrayFunctions;

import java.util.Scanner;

public class UserDefinedFloat {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of array");
		Float s =sc.nextFloat(); //4
		
		float a[]=new float[4];
		
		System.out.println("Print the array elements");
		for(int j=0;j<4;j++)
		{
			a[j]=sc.nextFloat();
		}
		System.out.println("print the user defined array");
		for(float ar:a)
		{
			System.out.println(ar);
		}
		
		

	}

}
