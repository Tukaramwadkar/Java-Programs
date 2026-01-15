//Q42. Mobile plan billing system:
 //● Input: Minutes used in a month 
// ● Logic: 
//○	Up to 100 mins → Base ₹199 
// 101–300 mins → ₹199 + ₹1/min for extra 
//○ 301–500 mins → ₹199 + ₹1.5/min for extra 
//○ Above 500 mins → ₹199 + ₹2/min for extra 
//● Output: Total monthly bill. 


import java.util.*;
public class MobileBilling
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter minutes used in month:");
		int min=sc.nextInt();
		
		double bill=199;
		
		if(min<=100)
		{
		bill=199;
		}
		else if(min<=300)
		{
		bill=(min-100) * 1.0;
		}
		else if(min<=500)
		{
		bill=(200*1.0)+(min -300)*1.5;
		}
		else
		{
		bill=(200*1.0)+(200 *1.5)+(min-500)*2.0;
		}
		
		System.out.println("Total monthly bill: Rs" +bill);
		
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac MobileBilling.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java MobileBilling
Enter minutes used in month:
450
Total monthly bill: Rs425.0

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java MobileBilling
Enter minutes used in month:
300
Total monthly bill: Rs200.0