// 16. Write a function to find the sum of cubes of first n natural numbers. 

import java.util.*;
public class SumCubeNaturalNumber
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
			int cube=i*i*i;
			sum=sum+cube;
		}
		System.out.println("Sum of cube of first " +n+ " th natural number is " +sum);
	}
}
*/


	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter n th term");
		int n=sc.nextInt();
		int res=sumofNatural(n);
		System.out.println("Sum of cube of first " +n+ " th natural number is " +res);
	}
	static int sumofNatural(int n)
	{
		int sum=0;
		for(int i=0; i<=n; i++)
		{
			int cube=i*i*i;
			sum=sum+cube;
		}
		return sum;
	}
}