// check the number is prime number or not

import java.util.*;
public class CheckPrime
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here");
		int num=sc.nextInt();
		int i=1;
		int count=0;
		
		while(i<=num)
		{
			if(num%i==0)
			{
				count++;
			}
			i++;
		}
		if(count==2)
		{
			System.out.println("number is prime number");
		}
		else
		{
			System.out.println("number is not prime number");
		}
	}
}
			
			
			
		
	