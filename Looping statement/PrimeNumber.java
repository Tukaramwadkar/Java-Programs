// display 1 to n th prime number

import java.util.*;
public class PrimeNumber
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter how many prime number you want to printl");
		int n=sc.nextInt();
		
		int count=0;
		int num=2;
		
		while(count<n)
		{
			int i=2;
			int flag=0;
			
			while(i<=num/2)
			{
				if(num%i==0)
				{
					flag=1;
					break;
					
				}
				i++;
			}
			
			if(flag==0)
			{
				System.out.println(num+ " ");
				count++;
			}
			
			num++;
		}
	}
}
			
				
			
			
			
		
