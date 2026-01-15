//check leap year

public class CheckLeapYear
{
	public static void main(String [] x)
	{
		int year=2024;
		
		if((year%4==0 && year%100!=0) || (year%400==0))
		{
			System.out.println("year is leap year");
		}
		else
		{
			System.out.println("year is not leap year");
		}
		
	}
}
		