//15. Write a function to find the sum of squares of first n natural numbers.

import java.util.*;
public class SumSquareNaturalNumber
{
	/*
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter n th term");
		int n=sc.nextInt();
		sumofNatural(n);
	}
	static void sumofNatural(int n)
	{
		int sum=0;
		for(int i=0; i<=n; i++)
		{
			int square=i*i;
			sum=sum+square;
		}
		System.out.println("Sum of square of first " +n+ " th natural number is " +sum);
	}
}
*/


	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter n th term");
		int n=sc.nextInt();
		int res=sumofNatural(n);
		System.out.println("Sum of square of first " +n+ " th natural number is " +res);
	}
	static int sumofNatural(int n)
	{
		int sum=0;
		for(int i=0; i<=n; i++)
		{
			int square=i*i;
			sum=sum+square;
		}
		return sum;
	}
}