/*
18. Check Leap Year 
● Create a class LeapYearChecker with a method isLeapYear to check 
if a year is a leap year. 
● Explanation: Implements logical conditions for leap year calculation.
*/

class LeapYearChecker
{
	void isLeapYear(int year)
	{
		if(year%400==0  || (year%4==0 && year%100!=0))
		{
			System.out.println("year is leap year");
		}
		else
		{
			System.out.println("year is not leap year");
		}
	}
}
public class Q18
{
	public static void main(String [] x)
	{
		LeapYearChecker l1=new LeapYearChecker();
		l1.isLeapYear(2024);
	}
}