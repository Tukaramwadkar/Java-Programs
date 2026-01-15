//Q10. Write a program in java to find the maximum repeating number in a given array.

import java.util.*;
public class MaxRepeating 
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]={2,3,3,5,3,4,1,7,7,7,7};
		
		int maxCount=0,result=a[0];
		
		System.out.println("Display array");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d]----->%d\n", i,a[i]);
		}
		int count=0;
		for(int i=0; i<a.length; i++)
		{
			for(int j=0; j<a.length; j++)
			{
				if(a[i]==a[j])
				{
					count++;
				}
			}
			
			if(count>maxCount)
			{
				maxCount=count;
				result=a[i];
			}
		}
		System.out.println("maximum repeating number is:" +result);
	}
}