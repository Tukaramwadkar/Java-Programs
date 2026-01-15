//Q.3 Check if Subarray with Given Sum Exists For a given sum, check if 
 //there’s a subarray with that sum using sliding window.
 

import java.util.*;
public class GivenSumExit
{
	public static void main(String [] x)
	{
		int a[]={1,4,20,3,10,5};
		int target=33;
		
		int start=0, currentsum=0;
		
		
		System.out.println("Display Array");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d]------> %d\n", i, a[i]);
		}
		
		for(int end=0;end<a.length; end++)
		{
			currentsum+=a[end];
			
			while(currentsum>target && start<=end)
			{
				currentsum-=a[start];
				start++;
			}
			if(currentsum==target)
			{
				system.out.println("subarray with sum" +target+ "exists!");
				
			}
		}
		System.out.println("No subarray with sum" +target+ "found");
	}
}