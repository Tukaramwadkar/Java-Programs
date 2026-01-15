//1. Write a function to check whether a number is prime or not. 

import java.util.*;
public class NumberPrime
{
	public static void main(String [] x)
	{	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to check");
		int num=sc.nextInt();
		
		isPrime(num);
	}
	static void isPrime(int num)
	{
		if(num<=1)
		{
			System.out.println(num+ "is  not prime number");
			return;
		}
		for(int i=2; i<=num/2; i++)
		{	
			if(num%i==0)
			{
				System.out.println(num+ "is not prime number");
				return;
			}
		}
		System.out.println(num+ "is prime number");
	}
}