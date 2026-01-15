// WAP Check year is leap or not
import java.util.*;
public class LeapYear
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter year here");
		int Year=sc.nextInt();
		
		if(Year%4==0)
		{
		System.out.println("year is Leap year");
		}
		else
		{
		System.out.println("year is not Leap year");
		}
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac LeapYear.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java LeapYear
Enter year here
2014
year is not Leap year

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java LeapYear
Enter year here
2000
year is Leap year