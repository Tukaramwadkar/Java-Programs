// Maximum sum of subarray of size k find the maximum sum of a subarray with size k

import java.util.*;
public class MaxSliding 
{
	public static void main(String [] in)
	{
		Scanner sc=new Scanner(System.in);
		
		int a[]=new int [9];
		int k=3;
		
		System.out.println("Enter value in Array");
		for(int i=0; i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println("Display Array");
		for(int i=0;i<a.length; i++)
		{
			System.out.printf("a[%d]----> %d\n", i ,a[i]);
		}
		
		int max=Integer.MIN_VALUE;
		int sum=0;
		
		for(int i=0;  i<k; i++)
		{
			sum+=a[i];
		}
		
		for(int i=k; i<a.length; i++)
		{
			sum=sum+a[i]-a[i-k];
			if(sum>max)
			{
				max=sum;
			}
		}
		System.out.printf(" max sum is %d\n", max);
	
	}
}
		
