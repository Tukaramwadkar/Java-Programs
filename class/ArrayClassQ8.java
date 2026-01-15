/*
Q8.Copy Array Elements into Another Array 
● Class: ArrayCopy 
● Functions: 
○ void inputArray(int arr[]) 
○ int[] copyArray(int arr[]) 
Logic: Loop through source array and store elements into new 
array.
*/

import java.util.*;
class ArrayCopy
{
	int a[];
	void inputArray(int arr[])
	{
		a=arr;
	}
	int [] copyArray()
	{
		int b[]=new int[a.length];
		for(int i=0; i<a.length; i++)
		{
			b[i]=a[i];
		}
		return b;
	}
}
public class ArrayClassQ8
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]=new int [5];
		System.out.println("Enter value in array");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		ArrayCopy c1=new ArrayCopy();
		c1.inputArray(a);
		
		int copiedArr[]=c1.copyArray();
		System.out.println("copied array is:");
		for(int i=0; i<copiedArr.length; i++)
		{
			System.out.print(copiedArr[i]+ " ");
		}
	}
}