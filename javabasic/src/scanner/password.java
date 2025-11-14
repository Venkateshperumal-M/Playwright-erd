package scanner;

import java.util.Scanner;

public class password 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		double bal=1000;
		
		System.out.println("Hi! what is your name.");
		
		String name=sc.nextLine();
		
		System.out.println("Enter your mobilenumber.");
		
		String mobnum=sc.nextLine();
		
		System.out.println("Enter your password");
		
		String pass=sc.nextLine();
		
		System.out.println("New password created successfully.");
		
		String pass1=pass;
		
		String choice="Change password";
		
		if(choice.equalsIgnoreCase("changepassword")&&pass==pass1)
		{
			System.out.println("Enter your new password");
			
			String newpass=sc.nextLine();
			
			pass=newpass;
			
			System.out.println("password changed successfully");
		}
		
		if(pass==pass1)
		{
			System.out.println("Hi! "+name);
			
			System.out.println("Your account balance is "+bal);
		}
	}
}
