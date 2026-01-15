/*
Q2. Calculate Sum of Array Elements 
● Class: ArraySum 
● Functions: 
○ void inputArray(int arr[]) 
○ int calculateSum(int arr[]) 
Logic: Traverse array and add all values to sum. 
*/

import java.util.*;
class ArraySum
{
	int a[];
	void inputArray(int m[])
	{
		a=m;
	}
	int calculateSum()
	{
		int sum=0;
		for(int i=0; i<a.length; i++)
		{
			sum=sum+a[i];
		}
		return sum;
	}
}
public class ClassArrayQ2
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		System.out.println("Enter value in array");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		
		ArraySum as=new ArraySum();
		as.inputArray(a);
		System.out.println("sum of array element is " +as.calculateSum());
	}
}