// print 1 to nth perfect number

import java.util.*;
public class NthPerfect
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter how many perfect number to display");
		int n=sc.nextInt();
		
		int count=0;
		int num=1;
		
		while(count<n)
		{
			int i=1;
			int sum=0;
			
			
			while(i<num)
			{
				if(num%i==0)
				{
					sum+=i;
				}
				i++;
			}
			if(sum==num)
			{
				System.out.println(num + " ");
				count++;
			}
			
			num++;
		}
	}
}