package collection;

import java.io.ObjectInputStream.GetField;
import java.util.ArrayList;
import java.util.List;

public class arraylist 
{
	public static void main(String[] args) {
		
		List<String> fruitnames=new ArrayList<String>();
		
		
		fruitnames.add("apple");
		
		fruitnames.add("pomogranate");
		
		fruitnames.add("guova");
		
		fruitnames.add("banana");
		
		fruitnames.add("grapes");
		
		fruitnames.add("grapes");//duplicate allows
		
		System.out.println(fruitnames);
		
		System.out.println("The fruitname "+fruitnames.get(4));
	}
}
