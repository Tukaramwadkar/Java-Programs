/*Print array elements at even indices. 
Input: arr = [4, 9, 7, 11, 6] 
Output: 4 7 6 
*/

import java.util.*;
public class PrintEvenIndices
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		
		int a[]={4,9,7,11,6};
		
		System.out.println("Display number");
		
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d]----> %d\n", i ,a[i]);
		}
		
		for(int i=0; i<a.length; i++)
		{
			if(i%2==0)
			{
				System.out.println("Even indices "+a[i]);
			}
		}
		
	}
}