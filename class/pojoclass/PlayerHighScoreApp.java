/*
4. Player High Score
Task:
 Create a Player class with fields: name and score.
 In the main method:
Create two individual Player objects.
Compare their scores and print the name of the player with the higher score.
Explanation:
 This helps to understand comparing fields between objects.
*/

import java.util.*;
class Player
{
	private String name;
	private int score;
	
	public void setName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return name;
	}
	
	public void setScore(int score)
	{
		this.score=score;
	}
	public int getScore()
	{
		return score;
	}
}

public class PlayerHighScoreApp
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		
		Player p1=new Player();
		System.out.println("Enter player1 name and score");
		String name1=sc.nextLine();
		int score1=sc.nextInt();
		sc.nextLine();
		p1.setName(name1);
		p1.setScore(score1);
		
		
		Player p2=new Player();
		System.out.println("Enter player2 name and score");
		String name2=sc.nextLine();
		int score2=sc.nextInt();
		p2.setName(name2);
		p2.setScore(score2);
		
		System.out.println("=================================================================");
		
		System.out.println("player 1:" +p1.getName()+   "|Score:" +p1.getScore());
		System.out.println("player 2:" +p2.getName()+  "|Score:" +p2.getScore());
		
		if(p1.getScore()>p2.getScore())
		{
			System.out.println("High Score:" +p1.getName());
		}
		else if(p2.getScore()>p1.getScore())
		{
			System.out.println("High Score:" +p2.getName());
		}
		else
		{
			System.out.println("Both player have the same score");
		}
	}
}


























