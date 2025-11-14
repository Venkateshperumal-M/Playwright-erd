package collection;

import java.util.HashSet;
import java.util.Set;

public class hashset 
{
	public static void main(String[] args) {
		
		Set<String> fn=new HashSet<String>();
		
		fn.add("apple");
		
		fn.add("grapes");
		
		fn.add("apple");//duplicate not allows
		
		System.out.println(fn);
		
		
	}
}
