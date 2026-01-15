/*Write a program in java to count all distinct pairs for a specific difference 
Expected Output: 
The given array is: 
5 2 3 7 6 4 9 8 
The distinct pairs for difference 5 are: [7, 2] [8, 3] [9, 4] 
Number of distinct pairs for difference 5 are: 3
*/

import java.util.*;
public class DistinctPair
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]={5,2,3,7,6,4,9,8};
		
		System.out.println("Display array");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d]-----> %d\n",i, a[i]);
		}
		for(int i=0; i<a.length; i++)
		{
			for(int j=i+1; j<a.length; j++)
			{
				if(a[i]>a[j])
				{
					if(a[i]-a[j]==5)
					{
						System.out.println(a[i]+ " , " +a[j]+ "  ");
					}
				}
					else if(a[j]-a[i]==5)
					{
						System.out.println(a[j]+ " , " +a[i]+ "  ");
					}
			}
		}
		
	}
}
