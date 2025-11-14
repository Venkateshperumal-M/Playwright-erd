package oops;
class account
{
	 double balance;
	
	public void setbalance(double amount)
	{
		if(amount>0)
		{
			balance=amount;
		}
	}
	public double getbalance()
	{
		return balance;
	}
}
public class encapsulation 
{
	public static void main(String[] args) {
		
		account acc=new account();
		
		acc.setbalance(5000.0);
		
		System.out.println(acc.getbalance());	
	}
}
