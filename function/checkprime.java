//4. Check Prime Number 
//   ○ Write a function isPrime(int n) that checks if a number is prime or not. 
//   ○ Use it in main() to test different inputs.

import java.util.*;
public class CheckPrime
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to check");
		int n=sc.nextInt();
		isPrime(n);
	}
	public static void isPrime(int n)
	{
		if(n<=1)
		{
			System.out.println(n+ " is not prime  number.");
			return;
		}
		for(int i=2; i<n/2; i++)
		{
			if(n%i==0)
			{
				System.out.println(n+ " is not prime number");
				return;
			}
			else
			{
				System.out.println(n+ " is not  prime number");
			}
		}
	
	}
}