//Sliding window problem

import java.util.*;
public class SlidingWindow
{
	public static void main(String  [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]=new int[9];
		int k=3;
		
		System.out.println("Enter value of array");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println("Display array");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d]------> %d\n", i, a[i]);
		}
		
		int max=Integer.MIN_VALUE;
		int sum=0;
		for(int i=0; i<k; i++)
		{
			sum=sum+a[i];
		}
		
		for(int i=k; i<a.length; i++)
		{
			sum=sum+a[i]-a[i-k];
			if(sum>max)
			{
				max=sum;
				
			}
		
		}
		System.out.printf("max value is %d\n", max);
		
		
	}
}