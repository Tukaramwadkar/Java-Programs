//Q18. Write a java program to remove duplicates values of array. 

import java.util.*;
public class  DuplicatesRemove
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]={1,2,3,4,3};
		
		System.out.println("Display Array");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d]---> %d\n", i, a[i]);
		}
		
		boolean flag=false;
		for(int i=0; i<a.length; i++)
		{
			for(int j=(i+1); j<a.length;j++)
			{
				if(a[i]==a[j])
				{
					flag=true;
					System.out.printf("Index of  (%d,%d)",i,j);
					break;
				}
				
			}
			if(flag)
			{
				System.out.println(" Duplicate found.");
			}
			else
			{
				System.out.println(" Duplicate not found.");
			}	
		}
			
				
	}
	
}