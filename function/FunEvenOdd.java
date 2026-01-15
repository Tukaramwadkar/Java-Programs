// 2. Check Even or Odd 
//  ○ Write a function isEven(int n) that returns true if the number is even, otherwise false. 
//  ○ Test the function with user input.

import java.util.*;
public class FunEvenOdd
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to check");
		int n=sc.nextInt();
		isEven(n);
	}
	public static void isEven(int n)
	{
		if(n%2==0)
		{
			System.out.println(n+ " is even");
		}
		else
		{
			System.out.println(n+ " is odd");
		}
	}
}