//Q40. Classify temperature reading: 
  
//   ●Input: Temperature in Celsius 
//● Logic: 
//   ○<0 → Freezing 
 //  ○ 0–20 → Cold 
 //  ○ 21–35 → Warm 
 //  ○ 35 → Hot 
 //  ●Output: Display weather type. 


import java.util.*;
public class DisplayWeather
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter temperature in celsius:");
		double temp=sc.nextDouble();
		
		if(temp<0)
		{
		System.out.println("Freezing");
		}
		else if(temp>=0 && temp<=20)
		{
		System.out.println("Cold");
		}
		else if(temp>=21  && temp<=35)
		{
		System.out.println("warm");
		}
		else if(temp==35)
		{
		System.out.println("Hot");
		}
		else
		{
		System.out.println("very hot");
		}
	}
}
		
		
//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac DisplayWeather.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java DisplayWeather
Enter temperature in celsius:
34
warm

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java DisplayWeather
Enter temperature in celsius:
45
very hot