//Q 1. Find the Maximum Subarray Sum (Brute Force) Problem.

import java.util.*;
public class MaxSumOfSubArray
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]=new int [9];
		int k=4;
		System.out.println("Enter values in array");
		
		for(int i=0;i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		
		int max=Integer.MIN_VALUE;
		for(int i=0; i<=(a.length-k);i++)
		{
			int sum=0;
			System.out.printf("window----->[" );
			
			for(int j=i; j<(i+k);j++)
			{
				sum=sum+a[j];
				System.out.print(a[j]);
				
				if(j<i+k-1)
				{
					System.out.print(" , ");
				}
			}
			System.out.printf(" ]=%d\n",sum);
			if(sum>max)
			{
				max=sum;
			}
		}
		System.out.printf("Max value is %d\n",max);
	}
}
		