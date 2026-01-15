/*
Q5.Count Even and Odd Numbers 
● Class: ArrayEvenOdd 
● Functions: 
○ void inputArray(int arr[]) 
○ int countEven(int arr[]) 
○ int countOdd(int arr[]) 
Logic: Use % 2 == 0 check. 
*/

import java.util.*;
class ArrayEvenOdd
{	
	int a[];
	void inputArray(int m[])
	{
		a=m;
	}
	int countEven()
	{
		int counteven=0;
		for(int i=0;i<a.length; i++)
		{
			if(a[i]%2==0)
			{
				counteven++;
			}
		}
		return counteven;
	}
	int countOdd()
	{
		int countodd=0;
		for(int i=0; i<a.length; i++)
		{
			if(a[i]%2!=0)
			{
				countodd++;
			}
		}
		return countodd;
	}
}
public class ArrayClassQ5
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner (System.in);
		int a[]=new int[5];
		System.out.println("Enter element in array");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		ArrayEvenOdd a1=new ArrayEvenOdd();
		a1.inputArray(a);
		System.out.println("Even count in array is " +a1.countEven());
		System.out.println("Odd count in array is " +a1.countOdd());
	}
}
		
	
		