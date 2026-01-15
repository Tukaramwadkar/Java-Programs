// 8. Write a function to check if a number is a perfect number.

import java.util.*;
public class PerfectNum
{
	/*
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your number");
		int num=sc.nextInt();
		isPerfect(num);
	}
	static void isPerfect(int num)
	{
		int sum=0;
		int original=num;
		for(int i=1; i<=num/2; i++)
		{
			if(num%i==0)
			{
				sum+=i;
			}
			
		}
		if(sum==original)
		{
			System.out.println("number is perfect num");
		}
		else
			System.out.println("num is not perfect");
	}
}
*/
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your number");
		int num=sc.nextInt();
		int original=num;
		int res=isPerfect(num);
		if(res==original)
		{
			System.out.println("number is perfect num");
		}
		else
			System.out.println("num is not perfect");
	}
	static int isPerfect(int num)
	{
		int sum=0;
		
		for(int i=1; i<=num/2; i++)
		{
			if(num%i==0)
			{
				sum+=i;
			}
			
		}
		return sum;
	}
}