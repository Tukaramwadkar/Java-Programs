/*
Q14. Find Pair of Elements with Given Sum
Class: ArrayPairSum
Functions:
void inputArray(int arr[])
void findPairs(int target)
Logic: Check all pairs (i, j) where arr[i] + arr[j] == target.
*/

import java.util.*;
class ArrayPairSum
{
	int a[];
	void inputArray(int arr1[])
	{
		a=arr1;
	}
	void findPairs(int a[], int target)
	{
		System.out.println("pairs are");
		for(int i=0;i<a.length; i++)
		{
			for(int j=i+1;j<a.length; j++)
			{
				if(a[i]+a[j]==target)
				{
					System.out.println(+a[i]+ " " +a[j]+ " ");
				}
			}
		}
	}
}
public class ArrayClassQ14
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
		
		System.out.println("Enter Target sum");
		int target=sc.nextInt();
		
		ArrayPairSum p1=new ArrayPairSum();
		p1.inputArray(a);
		p1.findPairs(a,target);
	}
}
		