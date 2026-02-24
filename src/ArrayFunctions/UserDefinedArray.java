package ArrayFunctions;

import java.util.Scanner;

public class UserDefinedArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of Array: ");
		int size =sc.nextInt(); //3
		
		int a[]=new int[4];
		
		System.out.println("Print the array elements");
		for(int i =0;i<4; i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Print the user defined array");
		
		for(int ar : a)
		{
			System.out.println("ar ");
		}
		
		

	}

}
