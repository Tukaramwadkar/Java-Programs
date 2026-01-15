//18. Write a function to count the number of digits in a given number.


import java.util.*;
public class CountDigit
{
	/*
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int num=sc.nextInt();
		countDigit(num);
	}
	static void countDigit(int num)
	{	int n=num;
		int count=0;
		while(num!=0)
		{
			int digit=num%10;
			count++;
			num=num/10;
		}
		System.out.println("no of digit in number is " +count);
	}
}
*/

	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int num=sc.nextInt();
		int n=num;
		int res=countDigit(num);
		System.out.println("no of digit in number is " +res);
	}
	static int countDigit(int num)
	{	
		int count=0;
		while(num!=0)
		{
			int digit=num%10;
			count++;
			num=num/10;
		}
		return count;
	}
}