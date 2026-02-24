package scannarDemo;

import java.util.Scanner;

public class Circumfarance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Radius:");
		double r = sc.nextDouble();
		
		double curcamfarance = 2 * Math.PI * r;
		
		System.out.println("curcamfarance of circle = "+curcamfarance);

	}

}
