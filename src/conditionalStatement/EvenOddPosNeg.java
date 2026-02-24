package conditionalStatement;

import java.util.Scanner;

public class EvenOddPosNeg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number:");
		int num = sc.nextInt();
		
		if(num > 0) {
			if(num %2 ==0) {
				System.out.println("Number is Even");
			}
			else {
				System.out.println("Number is Odd");	
			}
				
		}
		else {
			System.out.println("Number is Positive");
		}
}

}
