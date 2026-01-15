/*
 Q.8 Write a program in java to count the number of inversion in a given array 
Expected Output : 
The given array is : 1 9 6 4 5 
The inversions are: (9, 6) (9, 4) (9, 5) (6, 4) (6, 5) 
The number of inversion can be formed from the array is: 5
*/

import java.util.*;
public class InversionArray
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]={1,9,6,4,5};
		
		System.out.println("Display Array");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d]------> %d\n",i,a[i]);
		}
		
		for(int i=0; i<a.length-1; i++)
		{
			for(int j=i+1; j<a.length; j++)
			{
				if(a[i]>a[j])
				{
				System.out.printf("(%d,%d)",a[i],a[j]);
				}
			}
		}
	}
}