package conditionalStatement;

import java.util.Scanner;

public class TrafficLight {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Signal color:");
		
		String Signal = sc.nextLine();
		
		if(Signal.equals("Red"))
		{
			System.out.println("Stop");
		}
		else if(Signal.equals("Yellow"))
		{
			System.out.println("Ready");
		}
		else if(Signal.equals("Green"))
		{
			System.out.println("Go");
		}
		else
		{
			System.out.println("Invalid signal color");
		}
				

	}

}
