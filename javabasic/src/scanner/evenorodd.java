package scanner;

import java.util.Scanner;

public class evenorodd 
{
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Hi!,what is your name.");
		
		String name=sc.nextLine();
	
		System.out.println("Hi! "+name+". here check the number even or odd.");
		
		while(true)
		{
		
			System.out.println("Enter your number");
		
			int num=sc.nextInt();
		
			if(num%2==0)
			{
				System.out.println(num +" is even.");
			}
		
			else
			{
				System.out.println(num +" is odd.");
			}
		}
	}
}
