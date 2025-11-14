package collection;

import java.util.Scanner;

public class SimpleChatBot 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
	    System.out.println("🤖 ChatBot: Hello! Type 'bye' to exit.");
	    while (true) {
	    System.out.print("You: ");
	    String input = sc.nextLine().toLowerCase();
	    if (input.contains("bye"))
	    {
	    	System.out.println("🤖 ChatBot: Goodbye!");
	        break;
	    } 
	    else if (input.contains("name"))
	    {
	    	System.out.println("🤖 ChatBot: I’m your friendly Java bot!");
	    } else if (input.contains("how are you")) 
	    {
	    	System.out.println("🤖 ChatBot: I’m running perfectly in your Eclipse console 😎");
	    } else 
	    {
	    	System.out.println("🤖 ChatBot: Hmm... interesting!");
	    }
	 
	        //sc.close();
	        
	    }
	}
}
	


