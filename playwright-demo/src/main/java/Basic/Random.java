package Basic;

public class Random 
{
	public static void main(String[] args) 
	{
		java.util.Random r=new java.util.Random();
		
		int i=r.nextInt();
		
		System.out.println(i);
		
		String s=String.valueOf(i); 
		
		System.out.println(s);
		
		int i1=20;
		
		char c=(char)i;
		
		System.out.println(c);
	}
}
