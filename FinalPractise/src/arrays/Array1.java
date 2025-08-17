package arrays;

public class Array1 {

	public static void main(String[] args) {
		
		int[] a= {10,30,40,50,60};
		
		System.out.println("Arrays Using for Loop");
		
		for(int i=1;i<a.length;i++)
		{
			System.out.println(a[i]);
		}
		
		System.out.println("Arrays using for each Loop");
		
		
		for(int x:a)
		{
			System.out.println(x);
		}
		
	}

}
