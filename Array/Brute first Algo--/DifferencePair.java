/*Count All Pairs with Difference k 
Problem: 
Find all pairs (i, j) such that |arr[i] - arr[j]| = k. 
Example: 
Input: arr = [1, 5, 3, 4, 2], k = 2   
Output: (1,3), (5,3), (3,1), (4,2)
*/

import java.util.*;
public class DifferencePair
{
	public static void main(String [] x)
	{
		int a[]={1,5,3,4,2};
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Display Array");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d]------> %d\n", i,a[i]);
		}
		for(int i=0; i<a.length; i++)
		{
			for(int j=i+1; j<a.length; j++)
			{
				if(a[i]>a[j])
				{
					if(a[i]-a[j]==2)
					{
						System.out.println(a[i]+ "," +a[j]+ " ");
					}
				}
					else if(a[j]-a[i]==2)
					{
						System.out.println(a[j]+ "," +a[i]+ " " );
					}
				
			}
		}					
	}
}