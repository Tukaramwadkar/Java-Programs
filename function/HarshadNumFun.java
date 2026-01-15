//12. Write a function to check whether a number is a Harshad number (divisible by sum 
//  of its digits).

import java.util.*;
public class HarshadNumFun
{
/*
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your number");
		int num=sc.nextInt();
		isHarshad(num);
	}
	static void isHarshad(int num)
	{
		int originalnum=num;
		int sum=0;
		while(num>0)
		{
			int digit=num%10;
			sum+=digit;
			num=num/10;
		}
		if(originalnum%sum==0)
		{
			System.out.println("number is harshad number");
		}
		else
			System.out.println(" is not harshad number");
	}
}
*/

	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your number");
		int num=sc.nextInt();
		int originalnum=num;
		int res=isHarshad(num);
		if(originalnum%res==0)
		{
			System.out.println("number is harshad number");
		}
		else
			System.out.println(" is not harshad number");
	}
	static int isHarshad(int num)
	{
		
		int sum=0;
		while(num>0)
		{
			int digit=num%10;
			sum+=digit;
			num=num/10;
		}
		return sum;
	}
}