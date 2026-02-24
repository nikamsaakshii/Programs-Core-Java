package conditionalStatement;

import java.util.Scanner;

public class BloodDonation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Your Age:");
		int age = sc.nextInt();
		
		System.out.println("Enter your Weigth:");
		int weight = sc.nextInt();
		
		if(age>=18) {
			if(weight >= 50) {
				System.out.println("Eligible to donate blood");	
			}
			else
			{
				System.out.println("not eligible your weight is less than 50");
			}
		}
		else
		{
			System.out.println("not eligible your age is less than 18");
		}
	}
}
