//Q30. Write a java program to enter month number between(1-12) and print number of days
//in month using if else. How to print the number of days in a given month using
// if else in java programming. 


import java.util.*;
public class MonthNumber
{
	public static void main (String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter month number here (1-12)");
		int month=sc.nextInt();
		
		if(month==1)
		{
		System.out.println("January has 31 days");
		}
		else if(month==2)
		{
		System.out.println("Feb has 28 days");
		}
		else if(month==3)
		{
		System.out.println("March has 31 days");
		}
		else if(month==4)
		{
		System.out.println("April has 30 days");
		}
		else if(month==5)
		{
		System.out.println("May has 31 days");
		}
		else if(month==6)
		{
		System.out.println("June has 30 days");
		}
		else if(month==7)
		{
		System.out.println("July has 31 days");
		}
		else if(month==8)
		{
		System.out.println("August has 31 days");
		}
		else if(month==9)
		{
		System.out.println("September has 30 days");
		}
		else if(month==10)
		{
		System.out.println("Octomber has 31 days");
		}
		else if(month==11)
		{
		System.out.println("november has 30 days");
		}else if(month==12)
		{
		System.out.println("December has 31 days");
		}
		else 
		{
		System.out.println("Envalid month number");
		}
	}
}
		
		
//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac MonthNumber.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java MonthNumber
Enter month number here (1-12)
4
April has 30 days

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java MonthNumber
Enter month number here (1-12)
7
July has 31 days

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java MonthNumber
Enter month number here (1-12)
12
December has 31 days
	