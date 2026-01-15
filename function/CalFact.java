// 3. Calculate Factorial 
// ○ Write a function factorial(int n) that returns the factorial of a given 
// number. 
// ○ Call it from main() and display the factorial.

import java.util.*;
public class CalFact
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int n=sc.nextInt();
		int result=factorial(n);
		System.out.println("Factorial of " +n+ " is " +result);
	}
	public static int factorial(int n)
	{
		int fact=1;
		for(int i=1; i<=n; i++)
		{
			fact=fact*i;
		}
		return fact;
	}
}
			