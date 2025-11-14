package oops;

import java.util.Scanner;
class shop
{
	double apple=140;
	double orange=120;
	double pomogranate=180;
	double grapes=80;
	double gouva=90;
	double banana=50;
	
	public void apple()
	{
		System.out.println("Apple 1kg price is "+apple+".how much you want to buy?");
		
	}

	public void orange()
	{
		System.out.println("Orange 1kg price is "+orange+". how much you want to buy?");
		
	}
	
	public void pomogranate()
	{
		System.out.println("Pomogranate 1kg price is "+pomogranate+". how much you want to buy?");
		
	}
	
	public void grapes()
	{
		System.out.println("Grapes 1kg price is "+grapes+". how much you want to buy?");
		
	}
	
	public void gouva()
	{
		System.out.println("Gouva 1kg price is "+gouva+". how much you want to buy?");
		
	}
	
	public void banana()
	{
		System.out.println("Banana price is "+banana+". how much you want to buy?");
	}
}
public class fruitshop extends shop
{
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		shop sh=new shop();
		
		System.out.println("Hi! what is your name.");
		
		String name=sc.nextLine();
		
		System.out.println("Hi! "+name+". Here are your choices.1,apple 2,orange 3,pomogranate 4,grapes 5,gouva 6,banana.");
		
		System.out.println("What you want please type.");
		
		String choice=sc.nextLine();
		
		while(true)
		{
			
			if(choice.equalsIgnoreCase("apple"))
			{
				sh.apple();
				
				String appchoice=sc.nextLine();
				
				System.out.println("Thank you for visiting!");
				
				break;
			}
			
			if(choice.equalsIgnoreCase("orange"))
			{
				sh.orange();
				
				String orchoice=sc.nextLine();
				
				System.out.println("Thank you for visiting!");
			}
			
			if(choice.equalsIgnoreCase("pomogranate")) 
			{
				sh.pomogranate();
				
				String pomochoice=sc.nextLine();
				
				System.out.println("Thank you for visiting!");
				
				break;
			}
			
			if(choice.equalsIgnoreCase("grapes"))
			{
				sh.grapes();
				
				String grchoice=sc.nextLine();
				
				System.out.println("Thank you for visiting!");
			}
			
			if(choice.equalsIgnoreCase("gouva"))
			{
				sh.gouva();
				
				String gochoice=sc.nextLine();
				
				System.out.println("Thank you for visiting!");
			}
			
			if(choice.equalsIgnoreCase("banana"))
			{
				sh.banana();
				
				String banchoice=sc.nextLine();
				
				System.out.println("Thank you for visiting!");
			}
		}
	}
}
