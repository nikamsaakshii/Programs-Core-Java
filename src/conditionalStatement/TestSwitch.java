package conditionalStatement;

import java.util.Scanner;

public class TestSwitch {

	public static void main(String[] args) {
		

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1sr and 2nd number:");
		int num1 = sc.nextInt(),num2 = sc.nextInt();
		
		System.out.println("Enter choice: ");
		int ch = sc.nextInt();
		
		switch(ch)
		{
		
		case 1:
			System.out.println("Addition : "+(num1 + num2));
			break;
		case 2:
			System.out.println("Subsraction : "+(num1 - num2));
			break;
		case 3:
			System.out.println("Multiplication: "+(num1 * num2));
			break;
		case 4:
			System.out.println("Division: "+(num1 / num2));
			break;
		case 5:
			System.out.println("Modulus: "+(num1 % num2));
			break;
		default:
			System.out.println("Invalid number");
			break;
		}
	}

}
