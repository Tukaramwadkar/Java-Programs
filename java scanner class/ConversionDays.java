import java.util.*;
public class ConversionDays
{
		public static void main(String [] x)
		{
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter days here");
			int totalDay=sc.nextInt();
			
			int year=totalDay/365;
			int remainingdaysafteryear=totalDay%365;
			
			
			int month=remainingdaysafteryear/30;
			int remainingdaysaftermonth=remainingdaysafteryear%30;
			
			int week=remainingdaysaftermonth/7;
			int remainingdaysafterweek=remainingdaysaftermonth%7;
			
			int remainingdays=remainingdaysafterweek;
			
			System.out.println("year:"  +year);
			System.out.println("month:"  +month);
			System.out.println("week:"  +week);
			System.out.println("days:"  +remainingdays);
			
		}
}
			
			
//output

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>javac ConversionDays.java

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java ConversionDays
Enter days here
456
year:1
month:3
week:0
days:1

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java ConversionDays
Enter days here
876
year:2
month:4
week:3
days:5