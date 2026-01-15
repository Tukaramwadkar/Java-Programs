// 7. Write a function to print the factors of a number.

import java.util.*;
public class PrintFactorApp
{
	
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your number");
		int num=sc.nextInt();
		isFactor(num);
	}
	static void isFactor(int num)
	{
		System.out.println("factors of "+num+ " is ");
		for(int i=1;i<=num;i++)
		{
			if(num%i==0)
			System.out.print(i+ " ");
			
		}
		
	}
}
