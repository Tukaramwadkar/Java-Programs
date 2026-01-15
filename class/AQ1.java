/*
Q1. Find Maximum Element in Array 
● Class: ArrayMax 
● Functions: 
○ void inputArray(int arr[]) → take array input 
○ int findMax(int arr[]) → display maximum element 
○ int findMin(int arr[]) → display minimum element
*/

import java.util.Scanner;
class Array
{
	 int g[];
	void inputArray(int m[])
	{
		g=m;
	}
	int findMax()
	{
		int max=g[0];
		for(int i=0;i<g.length;i++)
		{
			if(g[i]>max)
			{
				max=g[i];
			}
		}
		retrun max;
}
public class ArrayMax
{
	public static void main(Strint x[])
	{
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		System.out.println("Enter the array elements");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		Array am=new Array();
		am.inputArray(a);
		System.out.println(am.findMax());
	}
}