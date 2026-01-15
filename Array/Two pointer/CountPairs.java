// Count Pairs with Given Sum Count how many pairs in an unsorted array
// sum up to a target using two pointers.

import java.util.*;
public class CountPairs
{	
	
	public static void main(String [] x)
	{
		int a[]={1,2,5,3,7,8,9};
		int targetsum=12;
		int count=0;
		
		
		
		for(int left=0, right=a.length-1; left<right;)
		{
			int sum=a[left]+a[right];
			
			if(sum==target)
			{
				count++;
				left++;
				right--;
			}
			else if(sum<target)
			{
				left++;
			}
			else
			{
				right--;
			}
			
		}
		
		
		System.out.println("count of pairs=" +count);
	}
}
		
			
			
		
				
