package oops;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class scannerage 
{
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		LocalDate today=LocalDate.now();
		
		System.out.println(today);
		
		System.out.println("Enter your date of birth 'yyyy-mm-dd'");
		String dob=sc.nextLine();
		
		LocalDate dateinput=LocalDate.parse(dob);
		
		System.out.println(dob);
		
		Period age=Period.between(dateinput,today);
		
		System.out.println("You are "+age.getYears()+" Years "+age.getMonths()+" months "+age.getDays()+" days.");
		
		/*int currentyear=today.getYear();
		
		int currentmonth=today.getMonthValue();
		
		int day=today.getDayOfMonth();
		
		System.out.println("Enter your birthday year eg(2004,2005...)");
		int birthyear=sc.nextInt();
		
		System.out.println("Enter your birthday month eg(may,october...)");
		int birthmonth=sc.nextInt();
		
		System.out.println("Enter your birthday eg(01,02,10...");
		int birthday=sc.nextInt();
		
		int age=currentyear-birthyear;
		
		if (birthmonth > currentmonth || (birthmonth == currentmonth && birthday > day)) {
		    age--;
		}*/
		
		
		
		//System.out.println("Your age is "+age+".");
	}
}
