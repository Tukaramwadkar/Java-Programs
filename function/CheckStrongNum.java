//9. Write a function to check if a number is a strong number (sum of factorial of digits = 
//      number).


import java.util.*;
public class CheckStrongNum
{
	/*
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your number");
		int num=sc.nextInt();
		isStrong(num);
	}
	static void isStrong(int num)
	{	
		int original=num;
		int sum=0;
		
		while(num>0)
		{
			int digit=num%10;
			
			int fact=1;
			for(int i=1; i<=digit; i++)
			{
				fact=fact*i;
			}
			sum=sum+fact;
			num=num/10;
		}
		if(sum==original)
		{
			System.out.println("number is Strong number");
		}
		else
		{
			System.out.println(" is not strong number ");
		}
	}
}
*/
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your number");
		int num=sc.nextInt();
		int original=num;
		int res=isStrong(num);
		if(res==original)
		{
			System.out.println("number is Strong number");
		}
		else
		{
			System.out.println(" is not strong number ");
		}
	}
	static int isStrong(int num)
	{	
		
		int sum=0;
		
		while(num>0)
		{
			int digit=num%10;
			
			int fact=1;
			for(int i=1; i<=digit; i++)
			{
				fact=fact*i;
			}
			sum=sum+fact;
			num=num/10;
		}
		return sum;
		
	}
}