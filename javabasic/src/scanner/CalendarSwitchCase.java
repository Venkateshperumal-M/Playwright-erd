package scanner;

import java.util.Scanner;

public class CalendarSwitchCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Hi! Enter month number (1-12): ");
            int month = sc.nextInt();

            int days = 0; // variable to store number of days
            String monthName = "";

            switch (month) {
                case 1:
                    monthName = "January";
                    days = 31;
                    break;
                case 2:
                    monthName = "February";
                    days = 28; // you can later add leap year logic
                    break;
                case 3:
                    monthName = "March";
                    days = 31;
                    break;
                case 4:
                    monthName = "April";
                    days = 30;
                    break;
                case 5:
                    monthName = "May";
                    days = 31;
                    break;
                case 6:
                    monthName = "June";
                    days = 30;
                    break;
                case 7:
                    monthName = "July";
                    days = 31;
                    break;
                case 8:
                    monthName = "August";
                    days = 31;
                    break;
                case 9:
                    monthName = "September";
                    days = 30;
                    break;
                case 10:
                    monthName = "October";
                    days = 31;
                    break;
                case 11:
                    monthName = "November";
                    days = 30;
                    break;
                case 12:
                    monthName = "December";
                    days = 31;
                    break;
                default:
                    System.out.println("Invalid number! Please enter a number between 1-12.");
                    continue; // skip rest of loop
            }

            // Print all dates of that month
            System.out.println("\n" + monthName + " - " + days + " days");
            System.out.println("Dates:");
            for (int i = 1; i <= days; i++) {
                System.out.print(i + " ");
                if (i % 10 == 0) // line break every 10 numbers for neat display
                    System.out.println();
            }
            System.out.println("\n");
        }
    }
}
