package HashSet;

import java.util.HashSet;
import java.util.Set;

public class Demo1 {

	public static void main(String[] args) {
		
		
		Set<String> hs=new HashSet<String>();
		
		
		System.out.println(hs.size());
		
		System.out.println(hs.add("Live Tech"));
		System.out.println(hs.add("Java"));
		System.out.println(hs.add("Selenium"));
		System.out.println(hs.add("TOSCA"));
		
		System.out.println(hs.size());
		
		System.out.println(hs.add("Live Tech"));
		System.out.println(hs.add("Java"));
		System.out.println(hs.add("Selenium"));
		System.out.println(hs.add("TOSCA"));
		
		System.out.println(hs.size());
		
		System.out.println(hs);
		
	}
	
	
	
	
	
	
}
