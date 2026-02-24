package scannarDemo;

import java.util.Scanner;

public class area {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Radius:");
		double r = sc.nextDouble();
		
		double area = Math.PI*r*r;
		
		System.out.println("Area of circle = "+area);
	}

}
