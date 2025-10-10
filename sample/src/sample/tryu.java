package sample;

public class tryu 
{
	public static void main(String[] args) 
	{
		 for(int i = 1; i <= 3; i++) {         // rows
	            for(int j = 1; j <= 3; j++) {     // columns
	                if(i == 1 || j == 1 || (i == 2 && j == 2)) {
	                    System.out.print("* ");
	                } else {
	                    System.out.print("  ");
	                }
	            }
	            System.out.println();
	        }
	}
}
