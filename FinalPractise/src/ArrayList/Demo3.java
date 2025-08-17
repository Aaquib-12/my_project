package ArrayList;

import java.util.ArrayList;
import java.util.List;

public class Demo3 {

	
	public static void main(String[] args) {
		
	List info1=new ArrayList();
	
	info1.add("Aaquib");
	info1.add(200);
	info1.add(99.9);
	
	System.out.println(info1);
	
	//String data= (String) info1.get(0);
	
	System.out.println(info1.get(0));
	
	
	List<String> info2=new ArrayList<String>();
	
	info2.add("Aaquib");
	info2.add("200");
	info2.add("99.9");
	System.out.println("Data: ");
	
	
	for(int i=0;i<info2.size();i++)
	{
		
		System.out.println(info2.get(i));
	}
	
	System.out.println("Data For Each: ");
	
	for(String temp:info2)
	{
		System.out.println(temp);
	}
	
		
	}
	
	
	
}
