package scannarDemo;

import java.util.Scanner;

public class TestScanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1st number");
		int num1 = sc.nextInt();
		
		System.out.println("Enter 2nd number");
		int num2 = sc.nextInt();
		
		int res = num1+num2;
		System.out.println("Addition : "+res);
	}

}
