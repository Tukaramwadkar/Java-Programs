import java.util.*;
public class FindDay
{
	public static void main(String []x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here (1-7)");
		int day=sc.nextInt();
		
		String dayName=(day==1)? "Sunday"
					    :(day==2)? "Monday"
						:(day==3)? "Tuesday"
						:(day==4)? "Wednesday"
						:(day==5)? "Thursday"
						:(day==6)? "Friday"
						:(day==7)? "Saturday"
						: "Invalid day";
		System.out.println(dayName);
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>javac FindDay.java

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java FindDay
Enter number here (1-7)
4
Wednesday

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java FindDay
Enter number here (1-7)
7
Saturday