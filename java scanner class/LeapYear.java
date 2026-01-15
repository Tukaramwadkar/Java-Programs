import java.util.*;
public class LeapYear
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter year here:");
		int year =sc.nextInt();
		
		String result= (year%4==0 && (year%100!=0 || year%400==0))? "year is Leap year"
					    :"year is not Leap year";
					
		System.out.println(result);
	}
}

