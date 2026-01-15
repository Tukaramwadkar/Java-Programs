// Q.8 Find Intersection of Two Sorted Arrays Return the intersection of 
//two sorted arrays using two pointers.

import java.util.*;
public class IntersectionOfArray
{
	public static void main(String [] x)
	{
		int a[]={1,2,4,5,6};
		int b[]={2,4,6,8};
		 
		 
		System.out.println("Intersection:");
		for(int i=0, j=0; i<a.length && j<b.length;)
		{
			if(a[i]==b[j])
			{
				System.out.print(a[i]+ " ");
				i++;
				j++;
			}
			else if(a[i]<b[j])
			{
				i++;
			}
			else
			{
				j++;
			}
		}
	}
}
		