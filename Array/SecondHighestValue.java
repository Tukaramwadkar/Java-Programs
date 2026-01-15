//WAP to find second highest value of array

import java.util.*;
public class SecondHighestValue
{
	public static void main(String [] x)
	{
		int a[]={10,30,50,20,40};
		
		System.out.println("Display the array");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d]------> %d\n",i,a[i]);
		}
		
		int max=Integer.MIN_VALUE;
		int secondMax=Integer.MIN_VALUE;
		
		for(int i=0; i<a.length; i++)
		{
			if(a[i]>max)
			{
				secondMax=max;
				max=a[i];
			}
			else if(a[i] > secondMax && a[i] !=max)
			{
				secondMax=a[i];
			}
		}
		System.out.println("Second highest value is:" +secondMax);
		
	}
}