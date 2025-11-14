package collection;

import java.util.Random;

public class RandomQuote {
	public static void main(String[] args) {
	        String[] quotes = {
	            "Code is like humor. When you have to explain it, it’s bad.",
	            "Experience is the name everyone gives to their mistake.",
	            "In order to be irreplaceable, one must always be different.",
	            "First, solve the problem. Then, write the cod."
	        };

	        int index = new Random().nextInt(quotes.length);
	        System.out.println("💡 Quote of the day:\n" + quotes[index]);
	   }
}


