// calculate factorial

import java.util.*;
public class FactFun
{
	public static void main(String [] x)
	{	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int num=sc.nextInt();
		
		factorial(num);
	}
	public static void factorial(int num)
	{
		int f=1;
		for(int i=1; i<=num; i++)
		{
			f=f*i;
		}
		System.out.println("Factorial is " +f);
	}
}