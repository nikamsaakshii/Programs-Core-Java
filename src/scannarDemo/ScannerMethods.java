package scannarDemo;

import java.util.Scanner;

public class ScannerMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		//float
		System.out.println("Enter floating number");
		float num1 = sc.nextFloat();
		
		
		//boolean
		System.out.println("Enter boolean number");
		boolean num2 = sc.nextBoolean();
		
		
		//character
		System.out.println("Enter character");
		char F = sc.next().charAt(0);
	
		
		//long
		System.out.println("Enter long number");
		long num3 = sc.nextLong();
		System.out.println(num3);
		
		//integer
		System.out.println("Enter integer number");
		int num4 = sc.nextInt();
	
		
		//string
		sc.nextLine();
		System.out.println("Enter string with spaces");
		String text = sc.nextLine();
	
		
		//double
		System.out.println("enter double number");
		double myDouble = sc.nextDouble();
		
		
		//output of all values
		
		System.out.println();
		
		System.out.println("float "+num1);
		System.out.println("boolean "+num2);
		System.out.println("This is your character: "+F);
		System.out.println("integer "+num4);
		System.out.println("string "+text);
		System.out.println("double "+myDouble);
		
		
		
		
		sc.close();
			
		
		
		

	}

}
