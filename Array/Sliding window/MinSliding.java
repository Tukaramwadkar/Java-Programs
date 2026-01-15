// Minimum sum of subarray of size k find the minimum sum of a subarray with size k

import java.util.*;
public class MinSliding
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		
		int a[]=new int [9];
		int k=3;
		
		System.out.println("Enter value in array");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println("Display Array");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d]------> %d\n", i, a[i]);
		}
		
		int min=Integer.MAX_VALUE;
		int sum=0;
		for(int i=0; i<k; i++)
		{
			sum+=a[i];
		}
		min=sum;
		for(int i=k; i<a.length; i++)
		{
			sum=sum+a[i]-a[i-k];
			if(sum<min)
			{
				min=sum;
			}
		}
		System.out.printf("min sum is %d\n", min);
		
	
	}
}
		
