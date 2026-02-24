package loops;

import java.util.Scanner;

public class WhileLoopExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter n: ");
		int n =sc.nextInt();
		
		int sum = 0,i =1;
		
		while(i<=n) 
		{
			sum += i;
			i++;
		}
		System.out.println("Sum = "+sum);
		

	}

}
