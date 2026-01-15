/*
Q9. Merge Two Arrays 
● Class: ArrayMerge 
● Functions: 
○ void inputArray(int arr1[], int arr2[]) 
○ int[] mergeArrays(int arr1[], int arr2[]) 
Logic: Create new array of size arr1.length + arr2.length and 
copy both arrays into it.
*/

import java.util.*;
class ArrayMerge
{
	int a[];
	int b[];
	void inputArray(int arr1[], int arr2[])
	{
		a=arr1;
		b=arr2;
	}
	int [] mergeArrays()
	{
		int c[]=new int [a.length+b.length];
		for(int i=0; i<a.length; i++)
		{
			c[i]=a[i];
		}
		for(int j=0; j<b.length; j++)
		{
			c[a.length+j]=b[j];
		}
		return c;
	}
}
public class ArrayClassQ9
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		System.out.println("Enter Element in first array");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		
		int b[]=new int[3];
		System.out.println("Enter Element in second array");
		for(int j=0; j<b.length;j++)
		{
			b[j]=sc.nextInt();
		}
		
		ArrayMerge m1=new ArrayMerge();
		m1.inputArray(a,b);
		
		int mergedArr[]=m1.mergeArrays();
		
		System.out.println("merge array is");
		for(int i=0; i<mergedArr.length; i++)
		{
			System.out.printf("c[%d]----> %d\n",i, mergedArr[i]);
		}
	}
}
		
		
		
		