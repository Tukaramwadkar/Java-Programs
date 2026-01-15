/*
Q13. Remove Duplicate Elements from Array
Class: ArrayRemoveDuplicate
Functions:
void inputArray(int arr[])
int[] removeDuplicate()
Logic: Use nested loop, copy only unique elements to new array.
*/

import java.util.*;
class ArrayRemoveDuplicate
{
	int a[];
	void inputArray(int arr[])
	{
		a=arr;
	}
	int[] removeDuplicate()
	{
		int temp[]=new int [a.length];
		int newSize=0;
		for(int i=0; i<a.length; i++)
		{
			boolean isDuplicate=false;
			for(int j=0; j<newSize; j++)
			{
				if(a[i]==temp[j])
				{
					isDuplicate=true;
					break;
				}
			}
			if(!isDuplicate)
			{
				temp[newSize]=a[i];
				newSize++;
			}
		}
		
		int unique[]=new int[newSize];
		for(int i=0; i<newSize; i++)
		{
			unique[i]=temp[i];
		}
		return unique;
	}
}
public class ArrayClassQ13
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		System.out.println("Enter Elements in array");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		
		ArrayRemoveDuplicate r1=new ArrayRemoveDuplicate();
		r1.inputArray(a);
		
		
		int result[]=r1.removeDuplicate();
		System.out.println("Array after removing duplicate");
		for(int i=0; i<result.length;i++)
		{
			System.out.print(result[i]+ " ");
		}
	}
}
		
					