//Q51: Write a Java program using a switch case to input a month number (1-12)
// and display the number of days in that month. Consider leap year for February. 
//Explanation: 
 //Use a switch for month numbers. For February, check if the year is a leap year
// using an if condition inside the case. 


import java.util.*;
public class MonthDays
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter month number(1-12):");
		int month=sc.nextInt();
		
		System.out.println("Enter year :");
		int year=sc.nextInt();
		
		switch(month)
		{
		case 1:
		case 3:
		case 5:
		case 7:
		case 8:
		case 10:
		case 12:
			System.out.println("31 Days");
			break;
		case 4:
		case 6:
		case 9:
		case 11:
			System.out.println("30 Days");
			break;
		case 2:
			if(year%4==0){
			System.out.println("29 days (leap year)");
			}
			else
			{
			System.out.println("28 days");
			}
			break;
		default:
			System.out.println("invalid month number");
		}
	
	}
}

			
		