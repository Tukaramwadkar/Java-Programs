/*
Q10. Count Frequency of Each Element 
● Class: ArrayFrequency 
● Functions: 
○ void inputArray(int arr[]) 
○ void countFrequency(int arr[]) 
Logic: For each element, count how many times it appears using 
nested loop.
*/

import java.util.*;
class ArrayFrequency
{
	int a[];
	void inputArray(int arr[])
	{
		a=arr;
	}
	void countFrequency()
	{
		boolean visited[]=new boolean[a.length];
		
		System.out.println("Element-->Frequency");
		for(int i=0; i<a.length; i++)
		{
			if(visited[i]==true)  //alredy countted
			{
				continue;
			}
			
			int count=1;
			for(int j=i+1; j<a.length; j++)
			{
				if(a[i]==a[j])
				{
					visited[j]=true;    //mark as counted
					count++;
				}
			}
			System.out.println(a[i]+ "-->" +count);
		}
	}
}
public class ArrayClassQ10
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]=new int[8];
		System.out.println("Enter element");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
			
		ArrayFrequency f1=new ArrayFrequency();
		f1.inputArray(a);
		f1.countFrequency();
	}
}
		
		
			
	
		
		
	