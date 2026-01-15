import java.util.*;
public class ConvertDays
{
	public static void main(String [] x)
	{	
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter days here:");
		int days=scanner.nextInt();
		
		int years=days/365;
		int rd=days%365;
		int month=rd/30;
		int rm=month%30;
		int weeks=rm/7;
		int Days=rm%7;
		
		System.out.println("years are" +years);
		System.out.println("month are" +month);
		System.out.println("weeks are" +weeks);
		System.out.println("Days are" +Days);
	}
}
		
		
		
		
		
		
		
		
	