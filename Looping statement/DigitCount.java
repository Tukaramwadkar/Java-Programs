// using while loop count the digit of numer

import java.util.*;
public class DigitCount
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here");
		int num=sc.nextInt();
		
		int count=0;
		
		if (num==0)
		{
			count=1;
		}
		else
		{
			while(num !=0)
			{
				num=num/10;
				count++;
			}
		}
		System.out.println("Number of digit"  +count);
		
	}
}
			
			
//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>javac DigitCount.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java DigitCount
Enter number here
234
Number of digit3
