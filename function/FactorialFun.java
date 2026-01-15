// 6. Write a function to calculate the factorial of a number (using loop only).

import java.util.*;
public class FactorialFun
{
/*
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to find factorial");
		int num=sc.nextInt();
		isFactorial(num);
	}
	static void isFactorial(int num)
	{
		int fact=1;
		while(num>0)
		{
			fact=fact*num;
			num--;
		}
		System.out.println("Factorial of num is " +fact);
	}
}
*/
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to find factorial");
		int num=sc.nextInt();
		int res=isFactorial(num);
		System.out.println("Factorial of num is " +res);
	}
	static int isFactorial(int num)
	{
		int fact=1;
		while(num>0)
		{
			fact=fact*num;
			num--;
		}
		return fact;
	}
}