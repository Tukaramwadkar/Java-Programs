//Q37. Check whether the month number is valid and display season. 
  
//    Input: 1 to 12 
//    Logic: if-else if to map to Winter/Spring/Summer/Autumn. 
//    Output: Season. 


import java.util.*;
public class MonthSeasonChecker
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter month number (1 to 12):");
		int month=sc.nextInt();
		
		if (month>=1 && month<=12)
		{
			if(month==12 || month==1 || month==2)
			{
			System.out.println("Winter");
			}
			else if(month>=3 && month<=5)
			{
			System.out.println("Spring");
			}
			else if(month>=6 && month<=8)
			{
			System.out.println("Summer");
			}
			else
			{
		    System.out.println("Autumn");
			}
		}
		else
		{
		System.out.println("Invalid month number");
		}
	}
}