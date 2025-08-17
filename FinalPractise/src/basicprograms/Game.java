package basicprograms;

import java.util.Scanner;

public class Game {

	public static void main(String[] args) {
		
		
		System.out.println("Enter Level Score");
		Scanner scan=new Scanner(System.in);
		int score=scan.nextInt();
		
		if(score>=3000)
		{
			System.out.println("Congratulations you have entered Level-2"+"\n Enter Level-2 score");
			score=scan.nextInt();
			
			if(score>=6000)
			{
				System.out.println("Congratulations you have entered Level-3"+"\n Enter Level-3 score");
				score=scan.nextInt();
				
				if(score>=9000)
				{
					System.out.println("Congratulations You have won the game");
				}
				else
					System.out.println("You are the Runner up");
			}
			else
				System.out.println("Nice attempt try next time");
			
		}
		else
			System.out.println("Very Bad Play");
	}

}
