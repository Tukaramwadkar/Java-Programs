//Q 7. Find Intersection of Two Arrays

import java.util.*;
public class IntersectionApp
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]={1,2,3};
		int b[]={2,3,4};
		
		System.out.println("First array");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d]--> %d\n",i,a[i]);
			
		}
		
		System.out.println("Second array");
		for(int i=0; i<b.length; i++)
		{
			System.out.printf("b[%d]--> %d\n",i,b[i]);
			
		}
		
		System.out.println("Combine element in both array");
		for(int i=0; i<a.length; i++)
		{
			for(int j=0; j<b.length; j++)
			{
				if(a[i]==b[j])
				{
					System.out.print(a[i]+ " ");
				}
			}
		}
	}
}
		