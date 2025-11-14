package oops;
class product
{
	String productname;
	String productid;
	double productprice;
	int productquantity;
	
	public void products(String productname,String productid,double productprice,int productquantity)
	{
		this.productid=productid;
		this.productname=productname;
		this.productprice=productprice;
		this.productquantity=productquantity;
	}
}
class adding 
{
	public void padd(String productname)
	{
		System.out.println("Product name is "+productname+".");
	}
	public void padd(String productname,String productid)
	{
		System.out.println("Product name is "+productname+" and product id is "+productid+".");
	}
	public void padd(String productname,String productid,double productprice)
	{
		System.out.println("Product name is "+productname+",product id is "+productid+" and product price is "+productprice+".");
	}
	public void padd(String productname,String productid,double productprice,int productquantity)
	{
		System.out.println("Product name is "+productname+",product id is "+productid+",product price is "+productprice+" and product quantity is "+productquantity);
	}
}
public class methodoverload 
{
	public static void main(String[] args) 
	{
		product p=new product();
		p.products("POCO M3", "101", 15000, 1);
		
		adding a=new adding();
		a.padd("POCO M3");
		a.padd("POCO M2 Pro", "101");
		a.padd("POCO X5", "102", 18000);
		a.padd("REDMI NOTE 5", "103", 10000, 1);
	}
}
