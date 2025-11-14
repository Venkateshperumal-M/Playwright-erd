package oops;
class fruit
{
	String fruitname;
	
	public void setfruitname(String fn)
	{
		this.fruitname=fn;
	}
	
	public String getfruitname()
	{
		return this.fruitname;
	}
	
}
public class encap1 
{
	public static void main(String[] args) 
	{
		fruit fn=new fruit();
		
		fn.setfruitname("apple");
		
		System.out.println(fn.getfruitname());
	}
}
