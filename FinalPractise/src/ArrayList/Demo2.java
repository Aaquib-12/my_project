package ArrayList;

import java.util.ArrayList;

public class Demo2 {

	public static void main(String[] args) {
		
		
		ArrayList<Integer> al=new ArrayList<Integer>();
		
		System.out.println(al.size());
	
		al.add(100);
	//	al.add(200.33);
		al.add(300);
		al.add(400);
		al.add(500);
	//	al.add("Live Tech");
		System.out.println(al.size());
		
		al.add(2,5000);
		al.add(3, 420);
		
		for(int i=0;i<al.size();i++)
		{
			System.out.println(al.get(i));
		}
		
		//using for each loop
		
		for(int temp: al)
		{
			System.out.println(temp);
		}
		
		
		
	}
	
	
	
	
}

