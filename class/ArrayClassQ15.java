/*
Q15.Find Intersection of Two Arrays
Class: ArrayIntersection
Functions:
void inputArrays(int arr1[], int arr2[])
void findIntersection()
Logic:
Compare elements of arr1 with arr2.
If common element found, print it (but avoid duplicates).
*/

import java.util.*;
class ArrayIntersection
{
	int a[];
	int b[];
	void inputArrays(int arr1[], int arr2[])
	{
		a=arr1;
		b=arr2;
	}
	void findIntersection()
	{
		System.out.println("intersection of array");
		for(int i=0; i<a.length; i++)
		{
			boolean alreadyPrinted=false;
			
			for(int k=0; k<i; k++)
			{
				if(a[i]==a[k])
				{
					alreadyPrinted=true;
					break;
				}
			}
			if(alreadyPrinted)     //skip element
				continue;
			
				
			for(int j=0; j<b.length; j++)
			{
				if(a[i]==b[j])
				{
					System.out.println(+a[i]);
					break;
				}
			}
		}
	}
}
public class ArrayClassQ15
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner (System.in);
		int a[]=new int [5];
		System.out.println("Enter Element in first array");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		
		int b[]=new int[4];
		System.out.println("Enter Element in second array");
		for(int j=0; j<b.length; j++)
		{
			b[j]=sc.nextInt();
		}
		
		ArrayIntersection In=new ArrayIntersection();
		In.inputArrays(a,b);
		In.findIntersection();
	}
}
	