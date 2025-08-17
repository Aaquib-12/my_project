package basicprograms;

import java.util.Scanner;

public class IdentifyCharacter {

	public static void main(String[] args) {
		
		
		System.out.println("Enter Character");
		Scanner scan=new Scanner(System.in);
		char ch=scan.next().charAt(0);
		
		if(ch>='A' && ch<='Z')
		{
			System.out.println("It is an Uppercase Alphabet");
		}
		
		else if(ch>='a' && ch<='z')
		{
			System.out.println("It is a Lowercase Alphabet");
		}

		else if(ch>='0' && ch<='9')
		{
			System.out.println("It is a Number");
		}
		
		else
			System.out.println("It is a Special Character");
	}

}
