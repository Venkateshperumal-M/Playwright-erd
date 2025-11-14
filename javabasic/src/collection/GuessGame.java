package collection;


	import java.util.Scanner;
	import java.util.Random;

	public class GuessGame {
	    public static void main(String[] args) {
	        Scanner input = new Scanner(System.in);
	        Random random = new Random();
	        int number = random.nextInt(100) + 1;
	        int guess = 0, attempts = 0;

	        System.out.println("🎯 Guess the number (1–100)!");

	        while (guess != number) {
	            System.out.print("Your guess: ");
	            guess = input.nextInt();
	            attempts++;

	            if (guess < number) System.out.println("Too low!");
	            else if (guess > number) System.out.println("Too high!");
	            else System.out.println("🎉 Correct! You guessed it in " + attempts + " tries!");
	        }
	        //input.close();
	    }
	}


