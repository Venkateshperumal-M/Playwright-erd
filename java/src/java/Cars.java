package java;
class Car
{
	String carbrand;
	int speed;
	
	public void display()
	{
		System.out.println("brand"+carbrand+"speed"+speed);
	}
}
public class Cars 
{
	public static void main(String[] args) {
		Car car1=new Car();
		car1.carbrand="BMW";
		car1.speed=100;
		
		car1.display();
	}
}
