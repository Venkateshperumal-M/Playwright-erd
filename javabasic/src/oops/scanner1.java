package oops;
import java.util.Scanner;

class choices {
    public void adding(double a,double b) {
        double a1=a+b;
        System.out.println("Your adding answer is "+a1);
    }
    
    public void deduction(double a,double b) {
        double a1=a-b;
        System.out.println("Your deduction answer is "+a1);
    }
    
    public void multiplication(double a,double b) {
        double a1=a*b;
        System.out.println("Your multiplication answer is "+a1);
    }
    
    public void division(double a,double b) {
        double a1=a/b;
        System.out.println("Your division answer is "+a1);
    }
    
    public void percentage(double a,double b) {
        double a1=a%b;
        System.out.println("Your percentage answer is "+a1);
    }
}

public class scanner1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Hi, What is your name");
        String name=sc.nextLine();
        System.out.println("Hi! "+name);
        
        System.out.println("Do you want calculator");
        String cal=sc.nextLine();
        
        if(cal.equalsIgnoreCase("yes")) {
            while(true) {
                System.out.println("1.adding");
                System.out.println("2.deduction");    
                System.out.println("3.multiplication");    
                System.out.println("4.division");
                System.out.println("5.percentage");    
                System.out.println("6.exit");    
                
                System.out.println("These are your choices. Which one would you like?");
                String choice=sc.nextLine();
                
                if(choice.equalsIgnoreCase("exit")) {
                    System.out.println("Thank you!");
                    break;
                }
                
                System.out.println("Enter your first number");
                double num1=sc.nextDouble();
                
                System.out.println("Enter your second number");
                double num2=sc.nextDouble();
                
                // Consume the leftover newline
                //sc.nextLine();
                
                if(choice.equalsIgnoreCase("adding")) {
                    choices c=new choices();
                    c.adding(num1, num2);
                } else if(choice.equalsIgnoreCase("deduction")) {
                    choices c=new choices();
                    c.deduction(num1, num2);
                } else if(choice.equalsIgnoreCase("multiplication")) {
                    choices c=new choices();
                    c.multiplication(num1, num2);
                } else if(choice.equalsIgnoreCase("division")) {
                    choices c=new choices();
                    c.division(num1, num2);
                } else if(choice.equalsIgnoreCase("percentage")) {
                    choices c=new choices();
                    c.percentage(num1, num2);
                } else {
                    System.out.println("Invalid request");
                }
                
              //  System.out.println("\nDo you want again yes/no?");
                
                //String again=sc.nextLine();
                
                sc.nextLine();
                
                System.out.println("\ndo you want again yes/no?"); 
                  String again=sc.nextLine();
                  
                 
             
                
                if(!again.equalsIgnoreCase("yes")) {
                    System.out.println("Thank you "+name);
                    break;
                }
            }
        }
        
        sc.close();
    }
}
