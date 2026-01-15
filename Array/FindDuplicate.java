//WAP to create an array and store 5 values in it and find duplicated values from the array. 

import java.util.*;
public class FindDuplicate
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		
		System.out.println("Enter element in array");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println("display the array");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("a[%d]----> %d\n",i, a[i]);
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
		

