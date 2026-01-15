/*
Q3. Calculate Average of Array Elements 
● Class: ArrayAverage 
● Functions: 
○ void inputArray(int arr[]) 
○ double findAverage(int arr[]) 
Logic: Use sum ÷ total elements. 
*/

import java.util.*;
class ArrayAverage
{
	int a[];
	void inputArray(int m[])
	{
		a=m;
	}
	double findAverage()
	{
		double avg=0;
		int sum=0;
		for(int i=0; i<a.length; i++)
		{
			sum=sum+a[i];
			avg=(double)sum/a.length;
		}
		return avg;
	}
}
public class ArrayClassQ3
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		System.out.println("Enter Elements in array");
		for(int i=0;i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		ArrayAverage av=new ArrayAverage();
		av.inputArray(a);
		
		System.out.println("avg of array is " +av.findAverage());
	}
}