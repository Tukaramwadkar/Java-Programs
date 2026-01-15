 /*Find Missing Number in 1 to N 
Problem: 
Find a missing number from 1 to N in array of N-1 size. 
Example: 
Input: [1, 2, 4, 5], N = 5   
Output: 3
*/

import java.util.*;
public class MissingNumberApp
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]={1,2,4,5};
		int missing=0;
		
		System.out.println("Display the array:");
		for(int  i=0; i<a.length; i++)
		{	
			System.out.printf("a[%d]------> %d\n", i, a[i]);
		}
		
		
		for(int i=1; i<a.length; i++)
		{
			boolean found=false;
			for(int j=0; j<a.length-1; j++)
			{
				if(a[j]==i)
				{
					found= true;
					break;
				}
			}
			if(!found)
			{
				missing=i;
				break;
			}
			
		}
			
		System.out.println("Missing element in array " +missing);
		
	}
}