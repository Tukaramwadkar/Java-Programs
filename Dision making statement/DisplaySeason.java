//Q59. Write a program using switch that takes a number (1-4) and displays a season: 
//1: Spring 
//2: Summer 
// 3: Autumn  4: Winter 
//Explanation: 
//Simple switch with four cases and default for invalid input. 


import java.util.*;
public class DisplaySeason
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("choose number between(1-4)");
		int choice=sc.nextInt();
		
		switch(choice)
		{
		case 1:
			System.out.println("Spring");
			break;
		case 2:
			System.out.println("Summer");
			break;
		case 3:
			System.out.println("Autumn");
			break;
		case 4:
			System.out.println("Winter");
			break;
		default:
			System.out.println("Invalid input");
			
		}
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac DisplaySeason.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java DisplaySeason
choose number between(1-4)
3
Autumn

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java DisplaySeason
choose number between(1-4)
4
Winter

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java DisplaySeason
choose number between(1-4)
2
Summer