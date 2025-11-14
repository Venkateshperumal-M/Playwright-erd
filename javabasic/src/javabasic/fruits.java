package javabasic;
class fruitname
{
	String Fruits;
	int price;
	
	public void a()
	{
		System.out.println("fruit name is "+Fruits+" and price is "+price+".");
	}
}
public class fruits
{
	public static void main(String[] args) {
		fruitname fn=new fruitname();
		fn.Fruits="apple";
		fn.price=120;
		
		fn.a();
		
		fruitname fn1=new fruitname();
		fn1.Fruits="pomogranete";
		fn1.price=180;
		
		fn1.a();
	}
}
