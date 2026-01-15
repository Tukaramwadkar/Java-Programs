//Q31. Write a java program to input week number(1-7) and print the corresponding day of week
// name using if else. How to print day of week using if else in java programming. 

import java.util.*;
public class WeekDays
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of days of week(1-7");
		int day=sc.nextInt();
		
		if(day==1)
		{
		System.out.println("days are monday");
		}
		else if(day==2)
		{
		System.out.println("days are tuesday");
		}
		else if(day==3)
		{
		System.out.println("days are wednesday");
		}
		else if(day==4)
		{
		System.out.println("days are thursday");
		}
		else if(day==5)
		{
		System.out.println("days are friday");
		}
		else if(day==6)
		{
		System.out.println("days are saturday");
		}
		else if(day==7)
		{
		System.out.println("days are sunday");
		}
		else
		{
		System.out.println("number are invalid");
		}
		
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac WeekDays.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java WeekDays
Enter number of days of week(1-7
6
days are saturday

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java WeekDays
Enter number of days of week(1-7
4
days are thursday

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java WeekDays
Enter number of days of week(1-7
11
number are invalid