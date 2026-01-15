/*
Q4. Problem:
 Create a POJO class Player with fields: playerId, name, runs, and matches. 
 Store details of 5 players using an array of objects. Perform the following operations:
Calculate the average runs per match for each player.
Find and display the player with the highest batting average.
Print the details of players whose batting average is above the team average.
Why?
 This teaches ratio calculations, finding max averages, and filtering players — same
 aggregation + comparison style.
 */
 
 
import java.util.*;
class Player
{
	private int playerId;
	private String name;
	private int run;
	private int matches;
	
	public void setPlayerId(int playerId)
	{
		this.playerId=playerId;
	}
	public int getPlayerId()
	{
		return playerId;
	}
	
	public void setName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return name;
	}
	
	public void setRun(int run)
	{
		this.run=run;
	}
	public int getRun()
	{
		return run;
	}
	
	public void setMatch(int matches)
	{
		this.matches=matches;
	}
	public int getMatch()
	{
		return matches;
	}
}

public class PlayerApp
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		Player ply[]=new Player[2];
		for(int i=0; i<ply.length; i++)
		{
			ply[i]=new Player();
			System.out.println("Enter  playerId:");
			int playerId=sc.nextInt();
			System.out.println("Enter  player name:");
			String name=sc.next();
			System.out.println("Enter  player runs:");
			int run=sc.nextInt();
			System.out.println("Enter  player matches:");
			int matches=sc.nextInt();
			
			ply[i].setPlayerId(playerId);
			ply[i].setName(name);
			ply[i].setRun(run);
			ply[i].setMatch(matches);
			
		}
		System.out.println("==============================================================");
		System.out.println("PlayerId      Name      Runs        Matches");
		for(int i=0; i<ply.length; i++)
		{
			System.out.println(ply[i].getPlayerId()+"       "+ply[i].getName()+"        "+ply[i].getRun()+"       "+ply[i].getMatch());
		}
		
		System.out.println("-----------------------------------------------------");
		double AvgRuns;
		for(int i=0; i<ply.length; i++)
		{
				AvgRuns=ply[i].getRun()/ply[i].getMatch();
				System.out.println(ply[i].getName()+"   Average runs:"+AvgRuns);
		}
		
		System.out.println("------------------------------------------------------");
		double totalAverage=0;
		for(int i=0; i<ply.length;i++)
		{
			 AvgRuns=AvgRuns;
			totalAverage+=AvgRuns;
			System.out.println(ply[i].getName()+ "   Average runs:" +totalAverage);
		}
		
		System.out.println("------------------------------------------------------");
		int highAvgPly=0;
		for(int i=1; i<ply.length; i++)
		{
			if(AvgRuns>highAvgPly)
			{
				highAvgPly=AvgRuns;
			}
			System.out.println("highest batting Average player:" +ply[i].getName()+"    Average " +highAvgPly);
		}
		
	}
}