package scanner;

import java.util.Scanner;

public class bank 
{
	Scanner sc=new Scanner(System.in);
	
	double balance=0;
	
	public void deposit()
	{
		System.out.println("Enter amount");
		
		double depo=sc.nextDouble();
		
		this.balance=balance+depo;
		
		System.out.println("Deposit sucessfull");
	}
	
	public void withdraw(double withdraw)
	{
		System.out.println("Enter Withdraw amt");
		
		if(withdraw<balance&&withdraw>0)
		{
			this
		}
	}
	public static void main(String[] args) 
	{
		
	}
}
