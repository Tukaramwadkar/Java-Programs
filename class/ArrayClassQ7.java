/*
Q7. Sort Array in Ascending Order 
● Class: ArraySort 
● Functions: 
○ void inputArray(int arr[]) 
○ void sortArray(int arr[]) 
Logic: Use Bubble Sort / Selection Sort.
*/

import java.util.*;
class ArraySort
{
	int a[];
	void inputArray(int arr[])
	{
		a=arr;
	}
	void sortArray()
	{
		for(int i=0; i<a.length-1; i++)
		{
			for(int j=i+1; j<a.length; j++)
			{
				if(a[i]>a[j])
				{
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		System.out.println("After sorting");
		for(int i=0; i<a.length; i++)
		{
			System.out.print(a[i]+ " ");
		}
		System.out.println();
	}
}
public class ArrayClassQ7
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		System.out.println("Enter Element in array");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		
		ArraySort s1=new ArraySort();
		s1.inputArray(a);
		
		s1.sortArray();
	}
}