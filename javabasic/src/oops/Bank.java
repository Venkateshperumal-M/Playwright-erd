//hi
package oops;

import java.util.Scanner;

class bank1
{
	
	private int bal=0;
	
	public void deposit(int amt)
	{
		this.bal=this.bal+amt;
		System.out.println("You have deposit "+amt+" successfully!");
	}
	
	public void withdraw(int amt)
	{
		if(amt<=bal)
		{
			
			this.bal=this.bal-amt;
			System.out.println("You have withdraw "+amt+" successfully");
		}
		else
		{
			System.out.println("Invalid amount");
		}
	}
	
	public void checkbal(String a)
	{
		if(a.equalsIgnoreCase("yes"))
		{
			System.out.println("Your account balance is "+bal);
		}
		
		else if(a.equalsIgnoreCase("no"))
		{
			System.out.println("Thank you!");
		}
		
		else
		{
			System.out.println("invalid request");
		}
	}
	
	public void checkbal1()
	{
		System.out.println("Your account balance is "+bal);
	}
}
public class Bank 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		while(true)
		{
			System.out.println("Hi! What is your name.");
			String name=sc.nextLine();
			
			System.out.println("Hi! "+name+".");
			System.out.println("Here are your choices please enter choice name.");
			System.out.println("Deposit");
			System.out.println("Withdraw");
			System.out.println("Check balance");
			
			String choice=sc.nextLine();
			
			bank1 b=new bank1();
			
			if(choice.equalsIgnoreCase("deposit"))
			{
				System.out.println("Enter your deposit amount");
				int depo=sc.nextInt();
		
				b.deposit(depo);
			}
		
			else if(choice.equalsIgnoreCase("withdraw"))
			{
				System.out.println("Enter your withdraw amount");
				int with=sc.nextInt();
		
				b.withdraw(with);
			}
			
			else if(choice.equalsIgnoreCase("checkbalance")||choice.equalsIgnoreCase("check balance"))
			{
				//sc.nextLine();
				//String bal=sc.nextLine();
				
				b.checkbal1();
			}
			
			else
			{
				System.out.println("invalid choice");
			}
		
			System.out.println("If you want to check your balance please enter 'yes'.");
			sc.nextLine();
			String ba=sc.nextLine();
		
			b.checkbal(ba);
			//b.deposit(1000);
			//b.withdraw(500);
			//b.checkbal();
		}
	}
}
