//Find Max Average of Subarray of Size K Find the maximum average of any 
//subarray of size k.

import java.util.*;
public class MaxAverageSubarray
{
	public static void main (String [] x)
	{
	
		int a[]={1,12,-5,-5,50,3};
		int k=4;
		
		double maxAvg=Double.NEGATIVE_INFINITY;
		
		for(int i=0; i<=a.length-k; i++)
		{
			int sum=0;
			
			for(int j=i; j<i+k; k++)
			{
				sum=sum+a[j];
			}
			
			double avg=(double)sum/k;
			if(avg>maxAvg)
			{
				maxAvg=avg;
			}
		}
		System.out.println("Maximum Average=" + maxAvg);
	}
}