package oops;

import java.util.Scanner;

public class scanner 
{
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		String choice;
		do
		{
			System.out.println("Enter your firstnumber");
			double firstnumber=sc.nextDouble();
		
			System.out.println("Enter your secondnumber");
			double secondnumber=sc.nextDouble();
		
			double add=firstnumber+secondnumber;
			System.out.println("Total number is "+add);
			
			 sc.nextLine(); // clear buffer
	            System.out.print("\nDo you want to take the quiz again? (yes/no): ");
	            choice = sc.nextLine();
		}
		while(choice.equalsIgnoreCase("yes"));
		
			System.out.println("Thank you");
		
	}
}
