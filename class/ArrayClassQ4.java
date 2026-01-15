/*
Q4. Search an Element in Array 
● Class: ArraySearch 
● Functions: 
○ void inputArray(int arr[]) 
○ boolean searchElement(int arr[], int key) 
Logic: Traverse array, check if key matches any element. 
*/

import java.util.*;
class ArraySearch
{
	int a[];

	void inputArray(int m[])
	{
		a=m;
	}
	boolean searchElement( int key)
	{
		for(int i=0; i<a.length; i++)
		{
			if(a[i]==key)
			{
				return true;
			}
		}
		return false;

	}
}
public class ArrayClassQ4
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
		ArraySearch a1=new 	ArraySearch();
		a1.inputArray(a);
		
		System.out.println("Enter element to search");
		int key=sc.nextInt();
		
		if(a1.searchElement(key))
		{
			System.out.println("key is found");
		}
		else
		{
			System.out.println("key is not found");	
		}
	}
}